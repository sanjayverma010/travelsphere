package com.travelsphere.favourites;

import com.travelsphere.auth.JwtTokenProvider;
import com.travelsphere.common.ApiResponse;
import com.travelsphere.favourites.dto.AddFavouriteRequest;
import com.travelsphere.favourites.dto.FavouriteDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/favourites")
@Tag(name = "Favourites", description = "Endpoints for managing user favorite tourist places")
public class FavouriteController {

    private final FavouriteService favouriteService;
    private final JwtTokenProvider jwtTokenProvider;

    public FavouriteController(FavouriteService favouriteService, JwtTokenProvider jwtTokenProvider) {
        this.favouriteService = favouriteService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    private String getEmailFromHeader(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7).trim();
            if (jwtTokenProvider.validateToken(token)) {
                return jwtTokenProvider.getEmailFromToken(token);
            }
        }
        return "tourist@travelsphere.com"; // Guest / demo user fallback
    }

    @GetMapping
    @Operation(summary = "List saved favourite places for the current user")
    public ResponseEntity<ApiResponse<List<FavouriteDto>>> getFavourites(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        String email = getEmailFromHeader(authHeader);
        List<FavouriteDto> list = favouriteService.getFavourites(email);
        return ResponseEntity.ok(ApiResponse.success("Favourites retrieved", list));
    }

    @PostMapping
    @Operation(summary = "Add a tourist destination to user favourites")
    public ResponseEntity<ApiResponse<FavouriteDto>> addFavourite(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody AddFavouriteRequest request) {
        String email = getEmailFromHeader(authHeader);
        FavouriteDto fav = favouriteService.addFavourite(email, request.getPlaceId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Place added to favourites", fav));
    }

    @DeleteMapping("/{placeId}")
    @Operation(summary = "Remove a destination from user favourites")
    public ResponseEntity<ApiResponse<Void>> removeFavourite(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @PathVariable String placeId) {
        String email = getEmailFromHeader(authHeader);
        favouriteService.removeFavourite(email, placeId);
        return ResponseEntity.ok(ApiResponse.success("Place removed from favourites", null));
    }
}
