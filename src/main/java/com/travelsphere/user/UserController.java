package com.travelsphere.user;

import com.travelsphere.auth.AuthService;
import com.travelsphere.auth.JwtTokenProvider;
import com.travelsphere.common.ApiResponse;
import com.travelsphere.common.UnauthorizedException;
import com.travelsphere.user.dto.ChangePasswordRequest;
import com.travelsphere.user.dto.UpdateProfileRequest;
import com.travelsphere.user.dto.UserDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "User Profile", description = "Endpoints for managing the authenticated user profile")
public class UserController {

    private final AuthService authService;
    private final JwtTokenProvider jwtTokenProvider;

    public UserController(AuthService authService, JwtTokenProvider jwtTokenProvider) {
        this.authService = authService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    private String extractEmailFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Authorization header missing or invalid Bearer format");
        }
        String token = authHeader.substring(7).trim();
        if (!jwtTokenProvider.validateToken(token)) {
            throw new UnauthorizedException("Invalid or expired JWT token");
        }
        return jwtTokenProvider.getEmailFromToken(token);
    }

    @GetMapping("/me")
    @Operation(summary = "Get current authenticated user profile")
    public ResponseEntity<ApiResponse<UserDto>> getProfile(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        String email = extractEmailFromHeader(authHeader);
        UserDto userDto = authService.getUserDtoByEmail(email);
        return ResponseEntity.ok(ApiResponse.success("User profile retrieved", userDto));
    }

    @PutMapping("/me")
    @Operation(summary = "Update current authenticated user profile")
    public ResponseEntity<ApiResponse<UserDto>> updateProfile(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody UpdateProfileRequest request) {
        String email = extractEmailFromHeader(authHeader);
        UserDto updated = authService.updateUserProfile(email, request.getFirstName(), request.getLastName());
        return ResponseEntity.ok(ApiResponse.success("Profile updated successfully", updated));
    }

    @PutMapping("/me/password")
    @Operation(summary = "Change password for the current user")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @Valid @RequestBody ChangePasswordRequest request) {
        String email = extractEmailFromHeader(authHeader);
        authService.changePassword(email, request.getCurrentPassword(), request.getNewPassword());
        return ResponseEntity.ok(ApiResponse.success("Password changed successfully", null));
    }

    @DeleteMapping("/me")
    @Operation(summary = "Delete user account and revoke all tokens")
    public ResponseEntity<ApiResponse<Void>> deleteAccount(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        String email = extractEmailFromHeader(authHeader);
        authService.deleteAccount(email);
        return ResponseEntity.ok(ApiResponse.success("Account deleted successfully", null));
    }
}
