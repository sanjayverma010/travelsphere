package com.travelsphere.user;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelsphere.auth.dto.LoginRequest;
import com.travelsphere.user.dto.ChangePasswordRequest;
import com.travelsphere.user.dto.UpdateProfileRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String validToken;

    @BeforeEach
    void setupToken() throws Exception {
        LoginRequest loginReq = new LoginRequest("tourist@travelsphere.com", "Tourist@123456");
        MvcResult res = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginReq)))
                .andExpect(status().isOk())
                .andReturn();
        String json = res.getResponse().getContentAsString();
        validToken = objectMapper.readTree(json).get("data").get("accessToken").asText();
    }

    @Test
    @DisplayName("Positive: Get current profile with valid Bearer token returns 200 OK")
    void testGetProfileSuccess() throws Exception {
        mockMvc.perform(get("/api/v1/users/me")
                        .header("Authorization", "Bearer " + validToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.email").value("tourist@travelsphere.com"));
    }

    @Test
    @DisplayName("Negative: Get profile without Authorization header returns 401 Unauthorized")
    void testGetProfileMissingAuth() throws Exception {
        mockMvc.perform(get("/api/v1/users/me"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Positive: Update profile with valid data returns 200 OK")
    void testUpdateProfileSuccess() throws Exception {
        UpdateProfileRequest request = new UpdateProfileRequest("RahulUpdated", "SharmaUpdated");

        mockMvc.perform(put("/api/v1/users/me")
                        .header("Authorization", "Bearer " + validToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.firstName").value("RahulUpdated"));
    }

    @Test
    @DisplayName("Negative: Update profile with blank firstName returns 400 Bad Request")
    void testUpdateProfileBlankName() throws Exception {
        UpdateProfileRequest request = new UpdateProfileRequest("", "ValidLast");

        mockMvc.perform(put("/api/v1/users/me")
                        .header("Authorization", "Bearer " + validToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Negative: Change password with incorrect current password returns 400 Bad Request")
    void testChangePasswordWrongCurrent() throws Exception {
        ChangePasswordRequest request = new ChangePasswordRequest("WrongPass123", "NewSecret@123");

        mockMvc.perform(put("/api/v1/users/me/password")
                        .header("Authorization", "Bearer " + validToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("Current password does not match")));
    }
}
