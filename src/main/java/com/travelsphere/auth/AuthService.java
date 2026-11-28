package com.travelsphere.auth;

import com.travelsphere.auth.dto.*;
import com.travelsphere.common.BadRequestException;
import com.travelsphere.common.ResourceNotFoundException;
import com.travelsphere.common.UnauthorizedException;
import com.travelsphere.user.User;
import com.travelsphere.user.dto.UserDto;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {

    private final JwtTokenProvider jwtTokenProvider;
    private final OtpService otpService;
    private final Map<String, User> userDatabase = new ConcurrentHashMap<>();
    private final Map<String, String> activeRefreshTokens = new ConcurrentHashMap<>(); // token -> email

    public AuthService(JwtTokenProvider jwtTokenProvider, OtpService otpService) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.otpService = otpService;

        // Seed an admin and sample user for immediate testing
        registerDefaultUser("admin@travelsphere.com", "Admin", "TravelSphere", "Admin@123456", Set.of("ADMIN", "USER"));
        registerDefaultUser("tourist@travelsphere.com", "Rahul", "Sharma", "Tourist@123456", Set.of("USER"));
    }

    private void registerDefaultUser(String email, String first, String last, String password, Set<String> roles) {
        String id = UUID.randomUUID().toString();
        String hash = hashPassword(password);
        User user = new User(id, first, last, email.toLowerCase(), hash, roles);
        userDatabase.put(email.toLowerCase(), user);
    }

    public AuthResponse register(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        if (userDatabase.containsKey(email)) {
            throw new BadRequestException("User with email " + email + " already exists");
        }

        String id = UUID.randomUUID().toString();
        String passwordHash = hashPassword(request.getPassword());
        User user = new User(id, request.getFirstName(), request.getLastName(), email, passwordHash, Set.of("USER"));
        userDatabase.put(email, user);

        String accessToken = jwtTokenProvider.generateAccessToken(email, user.getRoles());
        String refreshToken = jwtTokenProvider.generateRefreshToken(email);
        activeRefreshTokens.put(refreshToken, email);

        return new AuthResponse(accessToken, refreshToken, jwtTokenProvider.getAccessTokenValidityMs() / 1000, toDto(user));
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        User user = userDatabase.get(email);
        if (user == null || !verifyPassword(request.getPassword(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid email or password");
        }

        if (!user.isEnabled()) {
            throw new UnauthorizedException("Account is disabled. Contact support.");
        }

        String accessToken = jwtTokenProvider.generateAccessToken(email, user.getRoles());
        String refreshToken = jwtTokenProvider.generateRefreshToken(email);
        activeRefreshTokens.put(refreshToken, email);

        return new AuthResponse(accessToken, refreshToken, jwtTokenProvider.getAccessTokenValidityMs() / 1000, toDto(user));
    }

    /**
     * Step 1 of 2FA Login: Verify credentials and generate + dispatch a 6-digit OTP code.
     */
    public String generateLoginOtp(String email, String password) {
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new BadRequestException("Email and password are required");
        }
        String cleanEmail = email.trim().toLowerCase();
        User user = userDatabase.get(cleanEmail);
        if (user == null || !verifyPassword(password, user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid email or password");
        }
        if (!user.isEnabled()) {
            throw new UnauthorizedException("Account is disabled. Contact support.");
        }
        return otpService.generateAndSendOtp(cleanEmail, "2-Step Verification for Login");
    }

    /**
     * Step 2 of 2FA Login: Verify OTP code and return authenticated user session.
     */
    public AuthResponse loginWithOtp(String email, String password, String otp) {
        String cleanEmail = email.trim().toLowerCase();
        User user = userDatabase.get(cleanEmail);
        if (user == null || !verifyPassword(password, user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid email or password");
        }
        if (!user.isEnabled()) {
            throw new UnauthorizedException("Account is disabled. Contact support.");
        }
        if (!otpService.verifyOtp(cleanEmail, otp)) {
            throw new UnauthorizedException("Invalid or expired 2-step verification code");
        }
        String accessToken = jwtTokenProvider.generateAccessToken(cleanEmail, user.getRoles());
        String refreshToken = jwtTokenProvider.generateRefreshToken(cleanEmail);
        activeRefreshTokens.put(refreshToken, cleanEmail);

        return new AuthResponse(accessToken, refreshToken, jwtTokenProvider.getAccessTokenValidityMs() / 1000, toDto(user));
    }

    /**
     * Step 1 of 2FA Registration: Validate email and generate + dispatch a 6-digit OTP code.
     */
    public String generateRegisterOtp(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new BadRequestException("Email address is required");
        }
        String cleanEmail = email.trim().toLowerCase();
        if (userDatabase.containsKey(cleanEmail)) {
            throw new BadRequestException("User with email " + cleanEmail + " already exists");
        }
        return otpService.generateAndSendOtp(cleanEmail, "2-Step Verification for Account Registration");
    }

    /**
     * Step 2 of 2FA Registration: Verify OTP code and create new account.
     */
    public AuthResponse registerWithOtp(RegisterRequest request, String otp) {
        String cleanEmail = request.getEmail().trim().toLowerCase();
        if (!otpService.verifyOtp(cleanEmail, otp)) {
            throw new BadRequestException("Invalid or expired 2-step verification code");
        }
        return register(request);
    }

    public OtpService getOtpService() {
        return otpService;
    }

    /**
     * One-Click Google Authentication: Logs in existing user or automatically creates new account.
     */
    public UserDto loginOrRegisterGoogleUser(String email, String firstName, String lastName) {
        String cleanEmail = (email != null && !email.isBlank()) ? email.trim().toLowerCase() : "google.explorer@travelsphere.com";
        User user = userDatabase.get(cleanEmail);
        if (user == null) {
            String id = UUID.randomUUID().toString();
            String randomPass = UUID.randomUUID().toString();
            user = new User(id, firstName != null ? firstName : "Google", lastName != null ? lastName : "Explorer", cleanEmail, hashPassword(randomPass), Set.of("USER"));
            userDatabase.put(cleanEmail, user);
        }
        return toDto(user);
    }

    public AuthResponse googleLoginWithTokens(String email, String firstName, String lastName) {
        UserDto dto = loginOrRegisterGoogleUser(email, firstName, lastName);
        User user = userDatabase.get(dto.getEmail());
        String accessToken = jwtTokenProvider.generateAccessToken(user.getEmail(), user.getRoles());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getEmail());
        activeRefreshTokens.put(refreshToken, user.getEmail());
        return new AuthResponse(accessToken, refreshToken, jwtTokenProvider.getAccessTokenValidityMs() / 1000, dto);
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {
        String token = request.getRefreshToken();
        if (token == null || !jwtTokenProvider.validateToken(token) || !activeRefreshTokens.containsKey(token)) {
            throw new UnauthorizedException("Invalid or expired refresh token");
        }

        String email = activeRefreshTokens.remove(token); // Token rotation
        User user = userDatabase.get(email);
        if (user == null) {
            throw new UnauthorizedException("User no longer exists");
        }

        String newAccessToken = jwtTokenProvider.generateAccessToken(email, user.getRoles());
        String newRefreshToken = jwtTokenProvider.generateRefreshToken(email);
        activeRefreshTokens.put(newRefreshToken, email);

        return new AuthResponse(newAccessToken, newRefreshToken, jwtTokenProvider.getAccessTokenValidityMs() / 1000, toDto(user));
    }

    public void logout(String refreshToken) {
        if (refreshToken != null) {
            activeRefreshTokens.remove(refreshToken);
        }
    }

    public User getUserByEmail(String email) {
        User user = userDatabase.get(email.toLowerCase());
        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }
        return user;
    }

    public UserDto getUserDtoByEmail(String email) {
        return toDto(getUserByEmail(email));
    }

    public UserDto updateUserProfile(String email, String first, String last) {
        User user = getUserByEmail(email);
        if (first != null && !first.isBlank()) user.setFirstName(first);
        if (last != null && !last.isBlank()) user.setLastName(last);
        user.setUpdatedAt(Instant.now());
        return toDto(user);
    }

    public void changePassword(String email, String currentPass, String newPass) {
        User user = getUserByEmail(email);
        if (!verifyPassword(currentPass, user.getPasswordHash())) {
            throw new BadRequestException("Current password does not match");
        }
        user.setPasswordHash(hashPassword(newPass));
        user.setUpdatedAt(Instant.now());
    }

    public void deleteAccount(String email) {
        userDatabase.remove(email.toLowerCase());
        activeRefreshTokens.values().removeIf(e -> e.equalsIgnoreCase(email));
    }

    public int getTotalUsersCount() {
        return userDatabase.size();
    }

    public UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getRoles(), user.isEnabled());
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] salt = "TravelSphereSaltConstant".getBytes(StandardCharsets.UTF_8);
            md.update(salt);
            byte[] hashed = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashed);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not available", e);
        }
    }

    private boolean verifyPassword(String inputPassword, String storedHash) {
        return hashPassword(inputPassword).equals(storedHash);
    }
}
