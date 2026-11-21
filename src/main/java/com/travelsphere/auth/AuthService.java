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
    private final Map<String, User> userDatabase = new ConcurrentHashMap<>();
    private final Map<String, String> activeRefreshTokens = new ConcurrentHashMap<>(); // token -> email

    public AuthService(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;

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
