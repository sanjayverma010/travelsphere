$body = @{ data = '[out:json][timeout:10];(node["tourism"="attraction"](around:25000,28.6139,77.2090););out 5;' }
$res = Invoke-RestMethod -Uri "https://overpass-api.de/api/interpreter" -Method Post -Body $body -Headers @{ "User-Agent" = "TravelSphere/1.0" }
$res.elements | ForEach-Object { "$($_.tags.name) - $($_.lat), $($_.lon)" }
