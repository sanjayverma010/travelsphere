package com.travelsphere.trips;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelsphere.trips.dto.CreateTripRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.hamcrest.Matchers.greaterThan;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class TripControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Positive: Create custom trip itinerary returns 201 Created with computed distance")
    void testCreateTripSuccess() throws Exception {
        CreateTripRequest request = new CreateTripRequest(
                "Rajasthan Heritage Tour",
                "Exploring Jaipur and Udaipur",
                "2026-11-25",
                "2026-11-30",
                List.of("hawa-mahal", "amer-fort", "lake-pichola")
        );

        mockMvc.perform(post("/api/v1/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name").value("Rajasthan Heritage Tour"))
                .andExpect(jsonPath("$.data.stops").isArray())
                .andExpect(jsonPath("$.data.totalDistanceKm", greaterThan(0.0)));
    }

    @Test
    @DisplayName("Negative: Create trip with blank name returns 400 Bad Request")
    void testCreateTripBlankName() throws Exception {
        CreateTripRequest request = new CreateTripRequest("", "Description", "2026-11-25", "2026-11-30", List.of());

        mockMvc.perform(post("/api/v1/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Positive: List trips returns 200 OK")
    void testGetTripsSuccess() throws Exception {
        mockMvc.perform(get("/api/v1/trips"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("Negative: Get trip with invalid ID returns 404 Not Found")
    void testGetTripInvalidId() throws Exception {
        mockMvc.perform(get("/api/v1/trips/invalid-trip-id-12345"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Positive: Create then delete trip returns 200 OK")
    void testDeleteTripSuccess() throws Exception {
        CreateTripRequest request = new CreateTripRequest("Trip To Delete", "Test", "2026-12-01", "2026-12-02", List.of());
        MvcResult res = mockMvc.perform(post("/api/v1/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn();

        String id = objectMapper.readTree(res.getResponse().getContentAsString()).get("data").get("id").asText();

        mockMvc.perform(delete("/api/v1/trips/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
