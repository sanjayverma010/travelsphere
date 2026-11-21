package com.travelsphere.admin;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelsphere.admin.dto.CreatePlaceRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Positive: Get admin dashboard stats returns 200 OK with metrics")
    void testGetDashboardStats() throws Exception {
        mockMvc.perform(get("/api/v1/admin/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.totalPlaces", greaterThan(20)))
                .andExpect(jsonPath("$.data.totalUsers", greaterThan(0)))
                .andExpect(jsonPath("$.data.systemHealth", containsString("HEALTHY")));
    }

    @Test
    @DisplayName("Positive: Create new curated destination returns 201 Created")
    void testCreatePlaceSuccess() throws Exception {
        String uniqueId = "test-destination-" + System.currentTimeMillis();
        CreatePlaceRequest request = new CreatePlaceRequest(
                uniqueId,
                "Chandra Mahal Eco Sanctuary",
                "Wildlife",
                "Pristine forest sanctuary with diverse wildlife and trekking trails.",
                "Shimla, Himachal Pradesh",
                "https://images.unsplash.com/photo-1544735716-392fe2489ffa",
                31.1048,
                77.1734,
                4.8
        );

        mockMvc.perform(post("/api/v1/admin/places")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(uniqueId))
                .andExpect(jsonPath("$.data.name").value("Chandra Mahal Eco Sanctuary"));
    }

    @Test
    @DisplayName("Negative: Create duplicate destination ID returns 400 Bad Request")
    void testCreatePlaceDuplicate() throws Exception {
        CreatePlaceRequest request = new CreatePlaceRequest(
                "taj-mahal", // Already existing ID in catalog
                "Taj Mahal Duplicate",
                "Monument",
                "Duplicate description",
                "Agra, UP",
                "https://images.unsplash.com/photo-1564507592333-c60657eea523",
                27.1751,
                78.0421,
                4.9
        );

        mockMvc.perform(post("/api/v1/admin/places")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("already exists")));
    }

    @Test
    @DisplayName("Negative: Create destination with missing required fields returns 400 Bad Request")
    void testCreatePlaceMissingFields() throws Exception {
        CreatePlaceRequest request = new CreatePlaceRequest(
                "", // Blank ID
                "", // Blank name
                "Monument",
                "Description",
                "Location",
                null,
                null, // Missing latitude
                null, // Missing longitude
                4.5
        );

        mockMvc.perform(post("/api/v1/admin/places")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Negative: Delete nonexistent destination returns 404 Not Found")
    void testDeleteNonexistentPlace() throws Exception {
        mockMvc.perform(delete("/api/v1/admin/places/ghost-destination-id-999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }
}
