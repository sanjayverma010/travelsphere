package com.travelsphere.auth;

import com.travelsphere.auth.dto.*;
import com.travelsphere.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication", description = "Endpoints for user registration, authentication, token refresh and logout")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user account")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully", response));
    }

    @PostMapping("/login")
    @Operation(summary = "Login with email and password")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }

    @PostMapping("/otp/send-login")
    @Operation(summary = "2FA Step 1: Verify credentials and send 6-digit OTP code")
    public ResponseEntity<ApiResponse<String>> sendLoginOtp(@Valid @RequestBody LoginRequest request) {
        String code = authService.generateLoginOtp(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(ApiResponse.success("2FA verification code dispatched to " + request.getEmail(), "OTP sent successfully"));
    }

    @PostMapping("/otp/login-verify")
    @Operation(summary = "2FA Step 2: Verify 6-digit OTP code and complete login")
    public ResponseEntity<ApiResponse<AuthResponse>> loginWithOtp(@Valid @RequestBody OtpLoginRequest request) {
        AuthResponse response = authService.loginWithOtp(request.getEmail(), request.getPassword(), request.getOtp());
        return ResponseEntity.ok(ApiResponse.success("2FA Login successful", response));
    }

    @PostMapping("/otp/send-register")
    @Operation(summary = "2FA Step 1: Send registration verification code")
    public ResponseEntity<ApiResponse<String>> sendRegisterOtp(@RequestParam String email) {
        String code = authService.generateRegisterOtp(email);
        return ResponseEntity.ok(ApiResponse.success("2FA verification code dispatched to " + email, "OTP sent successfully"));
    }

    @PostMapping("/otp/register-verify")
    @Operation(summary = "2FA Step 2: Verify code and complete registration")
    public ResponseEntity<ApiResponse<AuthResponse>> registerWithOtp(@Valid @RequestBody OtpRegisterRequest request) {
        AuthResponse response = authService.registerWithOtp(request.toRegisterRequest(), request.getOtp());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully via 2FA", response));
    }

    @PostMapping("/google")
    @Operation(summary = "Google One-Click Authentication")
    public ResponseEntity<ApiResponse<AuthResponse>> googleLogin(
            @RequestParam(defaultValue = "explorer.google@gmail.com") String email,
            @RequestParam(defaultValue = "Rahul") String firstName,
            @RequestParam(defaultValue = "Explorer") String lastName) {
        AuthResponse response = authService.googleLoginWithTokens(email, firstName, lastName);
        return ResponseEntity.ok(ApiResponse.success("Google authentication successful", response));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh an access token using a refresh token")
    public ResponseEntity<ApiResponse<AuthResponse>> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        AuthResponse response = authService.refreshToken(request);
        return ResponseEntity.ok(ApiResponse.success("Token refreshed successfully", response));
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout user and revoke refresh token")
    public ResponseEntity<ApiResponse<Void>> logout(@RequestBody(required = false) RefreshTokenRequest request) {
        if (request != null) {
            authService.logout(request.getRefreshToken());
        }
        return ResponseEntity.ok(ApiResponse.success("Logged out successfully", null));
    }
}
