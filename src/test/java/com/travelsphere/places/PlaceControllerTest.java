package com.travelsphere.places;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThan;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PlaceController.class)
class PlaceControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void nearbyReturnsCuratedPlaces() throws Exception {
        mockMvc.perform(get("/api/v1/places/nearby")
                        .param("latitude", "28.6139")
                        .param("longitude", "77.2090")
                        .param("radius", "25"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThan(0)));
    }

    @Test
    void placeDetailsReturnsKnownPlace() throws Exception {
        mockMvc.perform(get("/api/v1/places/taj-mahal"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Taj Mahal"));
    }
}
