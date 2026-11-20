package com.travelsphere.favourites;

import com.travelsphere.common.ApiResponse;
import com.travelsphere.common.PagedResponse;
import com.travelsphere.places.Place;
import com.travelsphere.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/favourites")
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class FavouriteController {

    private final FavouriteService favouriteService;
    private final com.travelsphere.user.UserRepository userRepository;

    /**
     * GET /api/v1/favourites
     * Returns the authenticated user's favourites (paginated).
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<FavouriteDto>>> listFavourites(
            @AuthenticationPrincipal UserDetails userDetails,
            @PageableDefault(size = 20) Pageable pageable) {

        UUID userId = resolveUserId(userDetails);
        Page<Favourite> page = favouriteService.listFavourites(userId, pageable);
        Page<FavouriteDto> dtoPage = page.map(FavouriteDto::from);
        return ResponseEntity.ok(ApiResponse.success(PagedResponse.of(dtoPage)));
    }

    /**
     * POST /api/v1/favourites
     * Body: { "placeId": "<uuid>" }
     */
    @PostMapping
    public ResponseEntity<ApiResponse<FavouriteDto>> addFavourite(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody AddFavouriteRequest request) {

        UUID userId = resolveUserId(userDetails);
        Favourite favourite = favouriteService.addFavourite(userId, request.placeId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(FavouriteDto.from(favourite)));
    }

    /**
     * DELETE /api/v1/favourites/{placeId}
     */
    @DeleteMapping("/{placeId}")
    public ResponseEntity<ApiResponse<Void>> removeFavourite(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable UUID placeId) {

        UUID userId = resolveUserId(userDetails);
        favouriteService.removeFavourite(userId, userId, placeId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    // ── helpers ───────────────────────────────────────────────────────────────

    private UUID resolveUserId(UserDetails userDetails) {
        return userRepository.findByEmail(userDetails.getUsername())
                .map(User::getId)
                .orElseThrow(() -> new com.travelsphere.common.exception.ResourceNotFoundException(
                        "User", "email", userDetails.getUsername()));
    }

    // Inner request record
    public record AddFavouriteRequest(UUID placeId) {}

    // Inner DTO record
    public record FavouriteDto(Long id, UUID placeId, String placeName, java.time.Instant createdAt) {
        public static FavouriteDto from(Favourite f) {
            Place p = f.getPlace();
            return new FavouriteDto(f.getId(), p.getId(), p.getName(), f.getCreatedAt());
        }
    }
}
