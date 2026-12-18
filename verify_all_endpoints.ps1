# TravelSphere Complete Automated Positive & Negative Test Harness
$BaseUrl = "http://localhost:8080"
$Results = @()

function Record-Test {
    param(
        [string]$TestName,
        [string]$Endpoint,
        [string]$Method,
        [string]$TestCaseType,
        [int]$ExpectedStatus,
        [int]$ActualStatus,
        [bool]$Success,
        [string]$Details
    )
    $obj = [PSCustomObject]@{
        TestName       = $TestName
        Endpoint       = $Endpoint
        Method         = $Method
        Type           = $TestCaseType
        ExpectedStatus = $ExpectedStatus
        ActualStatus   = $ActualStatus
        Status         = if ($Success) { "PASS" } else { "FAIL" }
        Details        = $Details
    }
    $script:Results += $obj
    Write-Host ("[{0}] {1} ({2} {3}) -> Status {4} (Expected {5}): {6}" -f $obj.Status, $TestName, $Method, $Endpoint, $ActualStatus, $ExpectedStatus, $Details)
}

function Invoke-Api {
    param(
        [string]$Uri,
        [string]$Method = "GET",
        $Body = $null,
        $Headers = @{}
    )
    $params = @{
        Uri             = $Uri
        Method          = $Method
        Headers         = $Headers
        UseBasicParsing = $true
        ErrorAction     = "Stop"
    }
    if ($Body) {
        $params.ContentType = "application/json"
        $params.Body = ($Body | ConvertTo-Json -Depth 10)
    }
    try {
        $response = Invoke-WebRequest @params
        $respStr = ""
        if ($response.Content -is [byte[]]) {
            $respStr = [System.Text.Encoding]::UTF8.GetString($response.Content)
        } else {
            $respStr = [string]$response.Content
        }
        $jsonObj = $null
        try {
            $jsonObj = $respStr | ConvertFrom-Json
        } catch {}
        return @{
            StatusCode = [int]$response.StatusCode
            Content    = $respStr
            Json       = $jsonObj
        }
    } catch {
        $ex = $_.Exception
        $statusCode = 0
        $respStr = ""
        if ($ex.Response) {
            $statusCode = [int]$ex.Response.StatusCode
            try {
                $reader = New-Object System.IO.StreamReader($ex.Response.GetResponseStream())
                $respStr = $reader.ReadToEnd()
            } catch {}
        }
        $jsonObj = $null
        if ($respStr) {
            try {
                $jsonObj = $respStr | ConvertFrom-Json
            } catch {}
        }
        return @{
            StatusCode = $statusCode
            Content    = $respStr
            Json       = $jsonObj
            Error      = $_.ToString()
        }
    }
}

Write-Host "=========================================="
Write-Host "Starting TravelSphere Live Verification..."
Write-Host "=========================================="

# 1. Actuator Health
$res = Invoke-Api -Uri "$BaseUrl/actuator/health"
Record-Test "Actuator Health Check" "/actuator/health" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Json.status -eq "UP") "Health UP reported"

# 2. OpenAPI Documentation
$res = Invoke-Api -Uri "$BaseUrl/v3/api-docs"
Record-Test "OpenAPI 3.0 Specs" "/v3/api-docs" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Content -like "*TravelSphere*") "OpenAPI definition served"

# 3. Swagger UI
$res = Invoke-Api -Uri "$BaseUrl/swagger-ui/index.html"
Record-Test "Swagger UI Web Page" "/swagger-ui/index.html" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -in @(200, 302)) "Swagger UI accessible"

# 4. Auth - Registration (Negative: Blank fields)
$badReg = @{ firstName = ""; lastName = ""; email = "bad-email"; password = "" }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/register" -Method "POST" -Body $badReg
Record-Test "Auth Register Missing Fields" "/api/v1/auth/register" "POST" "Negative" 400 $res.StatusCode ($res.StatusCode -eq 400) "Rejected invalid registration input"

# 5. Auth - Registration (Positive)
$rand = Get-Random -Minimum 1000 -Maximum 9999
$testEmail = "voyager_$rand@travelsphere.test"
$testPassword = "SecureVoyagerPass123!"
$goodReg = @{
    firstName = "Aarav"
    lastName  = "Sharma"
    email     = $testEmail
    password  = $testPassword
}
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/register" -Method "POST" -Body $goodReg
$token = $null
if ($res.Json -and $res.Json.data -and $res.Json.data.accessToken) {
    $token = $res.Json.data.accessToken
}
Record-Test "Auth Register New User" "/api/v1/auth/register" "POST" "Positive" 201 $res.StatusCode ($res.StatusCode -in @(200, 201) -and $token -ne $null) "User created with JWT token"

# 6. Auth - Duplicate Registration (Negative)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/register" -Method "POST" -Body $goodReg
Record-Test "Auth Duplicate Registration" "/api/v1/auth/register" "POST" "Negative" 400 $res.StatusCode ($res.StatusCode -eq 400) "Rejected duplicate email"

# 7. Auth - Login (Negative: Wrong Password)
$badLogin = @{ email = $testEmail; password = "WrongPassword999!" }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/login" -Method "POST" -Body $badLogin
Record-Test "Auth Login Invalid Credentials" "/api/v1/auth/login" "POST" "Negative" 401 $res.StatusCode ($res.StatusCode -eq 401) "Rejected invalid credentials"

# 8. Auth - Login (Positive)
$goodLogin = @{ email = $testEmail; password = $testPassword }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/login" -Method "POST" -Body $goodLogin
if ($res.Json -and $res.Json.data -and $res.Json.data.accessToken) {
    $token = $res.Json.data.accessToken
}
Record-Test "Auth Login Valid Credentials" "/api/v1/auth/login" "POST" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $token -ne $null) "JWT token received successfully"

# 8a. 2FA - Send Login OTP (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/otp/send-login" -Method "POST" -Body $goodLogin
Record-Test "2FA Send Login OTP" "/api/v1/auth/otp/send-login" "POST" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Json.success -eq $true) "2FA verification code dispatched"

# 8b. 2FA - Send Register OTP (Positive)
$newOtpEmail = "otp_tester_$rand@travelsphere.test"
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/otp/send-register?email=$newOtpEmail" -Method "POST"
Record-Test "2FA Send Register OTP" "/api/v1/auth/otp/send-register" "POST" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Json.success -eq $true) "2FA registration code dispatched"

# 8c. 2FA - Verify Login Invalid OTP (Negative: Wrong Code)
$badOtpLogin = @{ email = $testEmail; password = $testPassword; otp = "000000" }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/auth/otp/login-verify" -Method "POST" -Body $badOtpLogin
Record-Test "2FA Login Invalid OTP" "/api/v1/auth/otp/login-verify" "POST" "Negative" 401 $res.StatusCode ($res.StatusCode -eq 401) "Rejected invalid 2FA code"

# 8d. Google One-Click Auth (Positive)
$googleEmail = "google_user_$rand@gmail.com"
$googleUri = "$BaseUrl/api/v1/auth/google?email=$googleEmail" + [char]38 + "firstName=Google" + [char]38 + "lastName=User"
$res = Invoke-Api -Uri $googleUri -Method "POST"
Record-Test "Google One-Click Authentication" "/api/v1/auth/google" "POST" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Json.data.accessToken -ne $null) "Google account authenticated with JWT"

# Headers for authenticated requests
$authHeaders = @{ Authorization = "Bearer $token" }

# 9. User Profile (Negative: Unauthorized)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/users/me" -Method "GET"
Record-Test "User Profile Unauthorized" "/api/v1/users/me" "GET" "Negative" 401 $res.StatusCode ($res.StatusCode -eq 401) "Protected endpoint blocked anonymous access"

# 10. User Profile (Positive: Authorized)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/users/me" -Method "GET" -Headers $authHeaders
$fetchedEmail = if ($res.Json -and $res.Json.data) { $res.Json.data.email } else { "" }
Record-Test "User Profile Authorized" "/api/v1/users/me" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $fetchedEmail -eq $testEmail) ("Profile fetched successfully for {0}" -f $fetchedEmail)

# 11. User Profile Update (Positive)
$updateProf = @{ firstName = "Aarav Modern"; lastName = "Sharma Explorer" }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/users/me" -Method "PUT" -Body $updateProf -Headers $authHeaders
$updatedFirst = if ($res.Json -and $res.Json.data) { $res.Json.data.firstName } else { "" }
Record-Test "User Profile Update" "/api/v1/users/me" "PUT" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $updatedFirst -eq "Aarav Modern") "Profile updated successfully"

# 12. Places Nearby - Delhi (Positive)
$delhiUrl = "$BaseUrl/api/v1/places/nearby?latitude=28.6139" + [char]38 + "longitude=77.2090" + [char]38 + "radius=25"
$res = Invoke-Api -Uri $delhiUrl
$placeCount = if ($res.Json) { $res.Json.Count } else { 0 }
Record-Test "Places Nearby Delhi (25km)" "/api/v1/places/nearby" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $placeCount -gt 0) ("Returned {0} destinations within 25km radius" -f $placeCount)

# 13. Places Nearby - Agra Taj Mahal Exact Proximity
$agraUrl = "$BaseUrl/api/v1/places/nearby?latitude=27.1751" + [char]38 + "longitude=78.0421" + [char]38 + "radius=10"
$res = Invoke-Api -Uri $agraUrl
$firstPlace = if ($res.Json -and $res.Json.Count -gt 0) { $res.Json[0].name } else { "" }
$firstDist = if ($res.Json -and $res.Json.Count -gt 0) { $res.Json[0].distanceKm } else { -1 }
Record-Test "Places Nearby Agra Proximity" "/api/v1/places/nearby" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $firstPlace -like "*Taj Mahal*" -and $firstDist -le 1.0) ("Top match: {0} ({1} km away)" -f $firstPlace, $firstDist)

# 14. Places Nearby - Category Filter (Positive)
$templeUrl = "$BaseUrl/api/v1/places/nearby?latitude=28.6139" + [char]38 + "longitude=77.2090" + [char]38 + "category=Temples"
$res = Invoke-Api -Uri $templeUrl
$firstCat = if ($res.Json -and $res.Json.Count -gt 0) { $res.Json[0].category } else { "" }
Record-Test "Places Nearby Category Filter (Temples)" "/api/v1/places/nearby" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $firstCat -eq "Temples") "Filtered results to Temples category"

# 15. Places By ID (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/taj-mahal"
$pName = if ($res.Json) { $res.Json.name } else { "" }
Record-Test "Place By ID Exists" "/api/v1/places/taj-mahal" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $pName -like "*Taj Mahal*") ("Fetched place: {0}" -f $pName)

# 16. Places By ID (Negative: Not Found)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/non-existent-place-999"
Record-Test "Place By ID Not Found" "/api/v1/places/non-existent-place-999" "GET" "Negative" 404 $res.StatusCode ($res.StatusCode -eq 404) "Returned 404 ResourceNotFound"

# 17. Places Categories (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/categories"
$catCount = if ($res.Json) { $res.Json.Count } else { 0 }
Record-Test "List Tourism Categories" "/api/v1/places/categories" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $catCount -ge 8) ("Retrieved {0} categories" -f $catCount)

# 18. Routing - Calculate Route (Positive)
$routeReq = @{
    originLat = 28.6139
    originLon = 77.2090
    destLat   = 27.1750
    destLon   = 78.0422
    mode      = "DRIVING"
}
$res = Invoke-Api -Uri "$BaseUrl/api/v1/routes/calculate" -Method "POST" -Body $routeReq
$distKm = if ($res.Json -and $res.Json.data) { $res.Json.data.distanceKm } else { 0 }
Record-Test "Route Calculation Delhi to Agra" "/api/v1/routes/calculate" "POST" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $distKm -gt 150) ("Calculated route: {0} km, duration {1} mins" -f $distKm, $res.Json.data.estimatedDurationMinutes)

# 19. Routing - Negative (Missing Coordinates)
$badRoute = @{ originLat = 28.6139 }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/routes/calculate" -Method "POST" -Body $badRoute
Record-Test "Route Calculation Missing Target" "/api/v1/routes/calculate" "POST" "Negative" 400 $res.StatusCode ($res.StatusCode -eq 400) "Rejected route calculation missing endpoints"

# 20. Favourites - Add Favourite (Positive)
$favReq = @{ placeId = "taj-mahal" }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/favourites" -Method "POST" -Body $favReq -Headers $authHeaders
Record-Test "Add Favourite Place" "/api/v1/favourites" "POST" "Positive" 201 $res.StatusCode ($res.StatusCode -in @(200, 201)) "Added place to user favourites"

# 21. Favourites - List Favourites (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/favourites" -Method "GET" -Headers $authHeaders
$favCount = if ($res.Json -and $res.Json.data) { $res.Json.data.Count } else { 0 }
Record-Test "List User Favourites" "/api/v1/favourites" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $favCount -ge 1) ("Retrieved {0} saved favourite(s)" -f $favCount)

# 22. Favourites - Remove Favourite (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/favourites/taj-mahal" -Method "DELETE" -Headers $authHeaders
Record-Test "Remove Favourite Place" "/api/v1/favourites/taj-mahal" "DELETE" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200) "Removed place from favourites"

# 23. Trips - Create Trip (Positive)
$tripReq = @{
    name        = "Golden Triangle Odyssey"
    description = "Delhi, Agra and Jaipur grand tour"
    startDate   = "2026-12-01"
    endDate     = "2026-12-07"
    placeIds    = @("india-gate", "taj-mahal", "hawa-mahal")
}
$res = Invoke-Api -Uri "$BaseUrl/api/v1/trips" -Method "POST" -Body $tripReq -Headers $authHeaders
$tripId = if ($res.Json -and $res.Json.data) { $res.Json.data.id } else { $null }
Record-Test "Create Multi-Stop Trip" "/api/v1/trips" "POST" "Positive" 201 $res.StatusCode ($res.StatusCode -in @(200, 201) -and $tripId -ne $null) ("Created trip with ID {0}" -f $tripId)

# 24. Trips - Get Trip By ID (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/trips/$tripId" -Method "GET" -Headers $authHeaders
Record-Test "Get Trip Details By ID" "/api/v1/trips/{id}" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Json.data.name -eq "Golden Triangle Odyssey") "Fetched planned itinerary with stops"

# 25. Trips - Negative (Non-existent Trip)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/trips/999999" -Method "GET" -Headers $authHeaders
Record-Test "Get Non-Existent Trip" "/api/v1/trips/999999" "GET" "Negative" 404 $res.StatusCode ($res.StatusCode -eq 404) "Returned 404 for unknown trip"

# 26. Trips - Delete Trip (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/trips/$tripId" -Method "DELETE" -Headers $authHeaders
Record-Test "Delete Trip By ID" "/api/v1/trips/{id}" "DELETE" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200) "Trip deleted successfully"

# 27. Reviews - Submit Review (Positive)
$revReq = @{
    rating  = 5
    title   = "Pure Majesty"
    comment = "Breathtaking architectural wonder. Must visit at sunrise!"
}
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/taj-mahal/reviews" -Method "POST" -Body $revReq -Headers $authHeaders
Record-Test "Submit Place Review" "/api/v1/places/{id}/reviews" "POST" "Positive" 201 $res.StatusCode ($res.StatusCode -in @(200, 201)) "Review created and rating updated"

# 28. Reviews - Negative (Invalid Rating > 5)
$badRev = @{ rating = 10; title = "Invalid"; comment = "Rating scale exceeded" }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/taj-mahal/reviews" -Method "POST" -Body $badRev -Headers $authHeaders
Record-Test "Submit Review Invalid Rating" "/api/v1/places/{id}/reviews" "POST" "Negative" 400 $res.StatusCode ($res.StatusCode -eq 400) "Rejected out-of-bounds rating (>5)"

# 29. Reviews - Get Place Reviews (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/taj-mahal/reviews" -Method "GET"
$revCount = if ($res.Json -and $res.Json.data) { $res.Json.data.Count } else { 0 }
Record-Test "Get Place Reviews List" "/api/v1/places/{id}/reviews" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $revCount -ge 1) ("Retrieved {0} review(s)" -f $revCount)

# 30. Admin - Dashboard Metrics (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/admin/dashboard" -Method "GET"
$totPlaces = if ($res.Json -and $res.Json.data) { $res.Json.data.totalPlaces } else { 0 }
Record-Test "Admin Dashboard Metrics" "/api/v1/admin/dashboard" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $totPlaces -gt 0) ("Total places: {0}, Total users: {1}" -f $totPlaces, $res.Json.data.totalUsers)

# 31. Admin - Add Custom Place (Positive)
$newPlace = @{
    id          = "chandra-prabha-wildlife"
    name        = "Chandra Prabha Wildlife Sanctuary"
    category    = "Wildlife"
    description = "Scenic sanctuary with waterfalls and rich biodiversity near Varanasi."
    location    = "Chandauli, Uttar Pradesh"
    latitude    = 24.9667
    longitude   = 83.1833
    image       = "https://images.unsplash.com/photo-1516426122078-c23e76319801"
    rating      = 4.6
}
$res = Invoke-Api -Uri "$BaseUrl/api/v1/admin/places" -Method "POST" -Body $newPlace
Record-Test "Admin Create New Destination" "/api/v1/admin/places" "POST" "Positive" 201 $res.StatusCode ($res.StatusCode -in @(200, 201)) "Admin created new tourist destination"

# 32. Admin - Negative (Missing Mandatory Fields)
$badPlace = @{ name = "Nameless Place" }
$res = Invoke-Api -Uri "$BaseUrl/api/v1/admin/places" -Method "POST" -Body $badPlace
Record-Test "Admin Create Invalid Place" "/api/v1/admin/places" "POST" "Negative" 400 $res.StatusCode ($res.StatusCode -eq 400) "Rejected incomplete destination payload"

# 33. Admin - Delete Place (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/admin/places/chandra-prabha-wildlife" -Method "DELETE"
Record-Test "Admin Delete Destination" "/api/v1/admin/places/{id}" "DELETE" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200) "Admin deleted tourist destination"

# 34. Cloud Cache Stats (Positive)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/cache-stats" -Method "GET"
Record-Test "Cloud Place Cache Stats" "/api/v1/places/cache-stats" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Json.curatedPlacesCount -gt 0) ("Cached regions: {0}, Curated places: {1}" -f $res.Json.cachedRegions, $res.Json.curatedPlacesCount)

# 35. Reverse Geocode GPS Coordinates (Positive)
$revGeoUrl = "$BaseUrl/api/v1/places/reverse-geocode?lat=22.7196" + [char]38 + "lon=75.8577"
$res = Invoke-Api -Uri $revGeoUrl -Method "GET"
Record-Test "Reverse Geocode GPS Coordinates" "/api/v1/places/reverse-geocode" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Json.city -ne $null) ("Resolved city: {0}" -f $res.Json.city)

# 36. IP Geolocation Resolve Endpoint (Positive or 503 if offline)
$res = Invoke-Api -Uri "$BaseUrl/api/v1/places/resolve-location?radius=25" -Method "GET"
Record-Test "Cloud IP Location Resolver" "/api/v1/places/resolve-location" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -in @(200, 503)) ("Status {0} (200 online / 503 offline)" -f $res.StatusCode)

# 37. Vaadin Web Frontend - Home View (Positive)
$res = Invoke-Api -Uri "$BaseUrl/" -Method "GET"
Record-Test "Vaadin Frontend Home View" "/" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200 -and $res.Content -like "*TravelSphere*") "Served responsive Vaadin application root"

# 38. Vaadin Web Frontend - Nearby View (Positive)
$res = Invoke-Api -Uri "$BaseUrl/nearby" -Method "GET"
Record-Test "Vaadin Frontend Nearby View" "/nearby" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200) "Served Leaflet interactive discovery page"

# 39. Vaadin Web Frontend - Trips View (Positive)
$res = Invoke-Api -Uri "$BaseUrl/trips" -Method "GET"
Record-Test "Vaadin Frontend Trips View" "/trips" "GET" "Positive" 200 $res.StatusCode ($res.StatusCode -eq 200) "Served Travel Itineraries page"

Write-Host "=========================================="
$passed = ($Results | Where-Object { $_.Status -eq "PASS" }).Count
$failed = ($Results | Where-Object { $_.Status -eq "FAIL" }).Count
$total = $Results.Count
Write-Host ("Summary: Total Tests: {0} | Passed: {1} | Failed: {2}" -f $total, $passed, $failed)
Write-Host "=========================================="

$Results | Export-Csv -Path "verification_results.csv" -NoTypeInformation
