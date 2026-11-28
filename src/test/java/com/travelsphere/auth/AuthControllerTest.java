package com.travelsphere.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelsphere.auth.dto.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AuthService authService;

    @Test
    @DisplayName("Positive: Register new user returns 201 Created and JWT tokens")
    void testRegisterSuccess() throws Exception {
        RegisterRequest request = new RegisterRequest("Amit", "Patel", "amit.patel" + System.currentTimeMillis() + "@example.com", "Password@123");

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken", notNullValue()))
                .andExpect(jsonPath("$.data.refreshToken", notNullValue()))
                .andExpect(jsonPath("$.data.user.email").value(request.getEmail().toLowerCase()));
    }

    @Test
    @DisplayName("Negative: Register with duplicate email returns 400 Bad Request")
    void testRegisterDuplicateEmail() throws Exception {
        String email = "dup" + System.currentTimeMillis() + "@example.com";
        RegisterRequest req1 = new RegisterRequest("User", "One", email, "Pass@12345");
        mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req1))).andExpect(status().isCreated());

        // Duplicate attempt
        RegisterRequest req2 = new RegisterRequest("User", "Two", email, "Pass@12345");
        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req2)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("already exists")));
    }

    @Test
    @DisplayName("Negative: Register with invalid email format returns 400 Bad Request")
    void testRegisterInvalidEmail() throws Exception {
        RegisterRequest request = new RegisterRequest("Invalid", "User", "not-an-email", "Password@123");

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errors", hasItem(containsString("email"))));
    }

    @Test
    @DisplayName("Negative: Register with short password returns 400 Bad Request")
    void testRegisterShortPassword() throws Exception {
        RegisterRequest request = new RegisterRequest("Short", "Pass", "short@example.com", "123");

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errors", hasItem(containsString("at least 6 characters"))));
    }

    @Test
    @DisplayName("Positive: Login with correct credentials returns 200 OK and JWT")
    void testLoginSuccess() throws Exception {
        LoginRequest request = new LoginRequest("tourist@travelsphere.com", "Tourist@123456");

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken", notNullValue()))
                .andExpect(jsonPath("$.data.user.email").value("tourist@travelsphere.com"));
    }

    @Test
    @DisplayName("Negative: Login with wrong password returns 401 Unauthorized")
    void testLoginWrongPassword() throws Exception {
        LoginRequest request = new LoginRequest("tourist@travelsphere.com", "WrongPassword999!");

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("Invalid email or password")));
    }

    @Test
    @DisplayName("Positive: Refresh token rotates token and returns new access token")
    void testRefreshTokenSuccess() throws Exception {
        LoginRequest loginReq = new LoginRequest("tourist@travelsphere.com", "Tourist@123456");
        MvcResult result = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginReq)))
                .andExpect(status().isOk())
                .andReturn();

        String responseBody = result.getResponse().getContentAsString();
        String refreshToken = objectMapper.readTree(responseBody).get("data").get("refreshToken").asText();

        RefreshTokenRequest refreshReq = new RefreshTokenRequest(refreshToken);
        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(refreshReq)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken", notNullValue()));
    }

    @Test
    @DisplayName("Negative: Refresh with forged token returns 401 Unauthorized")
    void testRefreshInvalidToken() throws Exception {
        RefreshTokenRequest request = new RefreshTokenRequest("invalid.forged.jwt.token");

        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Positive: 2FA Send Login OTP dispatches code successfully")
    void testSendLoginOtpSuccess() throws Exception {
        LoginRequest req = new LoginRequest("tourist@travelsphere.com", "Tourist@123456");
        mockMvc.perform(post("/api/v1/auth/otp/send-login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message", containsString("2FA verification code dispatched")));
    }

    @Test
    @DisplayName("Positive: 2FA Login with correct OTP returns JWT tokens")
    void testLoginWithOtpSuccess() throws Exception {
        String email = "tourist@travelsphere.com";
        String pass = "Tourist@123456";

        // Generate OTP
        String otp = authService.generateLoginOtp(email, pass);

        OtpLoginRequest req = new OtpLoginRequest(email, pass, otp);
        mockMvc.perform(post("/api/v1/auth/otp/login-verify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken", notNullValue()))
                .andExpect(jsonPath("$.data.user.email").value(email));
    }

    @Test
    @DisplayName("Negative: 2FA Login with invalid OTP returns 401 Unauthorized")
    void testLoginWithInvalidOtp() throws Exception {
        String email = "tourist@travelsphere.com";
        String pass = "Tourist@123456";

        authService.generateLoginOtp(email, pass);

        OtpLoginRequest req = new OtpLoginRequest(email, pass, "000000"); // wrong OTP
        mockMvc.perform(post("/api/v1/auth/otp/login-verify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("2-step verification")));
    }

    @Test
    @DisplayName("Positive: 2FA Registration with OTP creates account successfully")
    void testRegisterWithOtpSuccess() throws Exception {
        String email = "otpuser" + System.currentTimeMillis() + "@travelsphere.com";
        String otp = authService.generateRegisterOtp(email);

        OtpRegisterRequest req = new OtpRegisterRequest("Dev", "Tester", email, "DevPass@123", otp);
        mockMvc.perform(post("/api/v1/auth/otp/register-verify")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken", notNullValue()))
                .andExpect(jsonPath("$.data.user.email").value(email));
    }

    @Test
    @DisplayName("Positive: Google One-Click Auth registers/logs in and returns tokens")
    void testGoogleAuthSuccess() throws Exception {
        mockMvc.perform(post("/api/v1/auth/google")
                        .param("email", "google.tester@gmail.com")
                        .param("firstName", "Priya")
                        .param("lastName", "Verma"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken", notNullValue()))
                .andExpect(jsonPath("$.data.user.email").value("google.tester@gmail.com"))
                .andExpect(jsonPath("$.data.user.firstName").value("Priya"));
    }
}
