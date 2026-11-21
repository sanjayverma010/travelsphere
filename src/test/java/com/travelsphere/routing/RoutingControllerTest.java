package com.travelsphere.routing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelsphere.routing.dto.RouteCalculationRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class RoutingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Positive: Calculate valid route between Delhi and Agra returns 200 OK")
    void testCalculateRouteSuccess() throws Exception {
        RouteCalculationRequest request = new RouteCalculationRequest(28.6139, 77.2090, 27.1751, 78.0421, "DRIVING");

        mockMvc.perform(post("/api/v1/routes/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.distanceKm", greaterThan(150.0)))
                .andExpect(jsonPath("$.data.estimatedMinutes", greaterThan(60)))
                .andExpect(jsonPath("$.data.steps", hasSize(greaterThan(0))))
                .andExpect(jsonPath("$.data.navigationUrl", containsString("google.com/maps")));
    }

    @Test
    @DisplayName("Negative: Out of range latitude (95 degrees) returns 400 Bad Request")
    void testCalculateRouteInvalidLatitude() throws Exception {
        RouteCalculationRequest request = new RouteCalculationRequest(95.0, 77.2090, 27.1751, 78.0421, "DRIVING");

        mockMvc.perform(post("/api/v1/routes/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("Latitude must be between -90 and 90")));
    }

    @Test
    @DisplayName("Negative: Missing destination coordinates returns 400 Bad Request")
    void testCalculateRouteMissingCoordinates() throws Exception {
        RouteCalculationRequest request = new RouteCalculationRequest(28.6139, 77.2090, null, null, "DRIVING");

        mockMvc.perform(post("/api/v1/routes/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Positive: Get alternative routes returns multiple options")
    void testGetAlternativesSuccess() throws Exception {
        RouteCalculationRequest request = new RouteCalculationRequest(28.6139, 77.2090, 27.1751, 78.0421, "DRIVING");

        mockMvc.perform(post("/api/v1/routes/alternatives")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data", hasSize(2)));
    }
}
