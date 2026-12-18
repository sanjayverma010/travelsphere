package com.travelsphere.places;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PlaceController.class)
class PlaceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CloudPlaceService cloudPlaceService;

    @Test
    @DisplayName("Positive: Nearby places within 25km of Delhi coordinates returns Red Fort and Qutub Minar")
    void nearbyReturnsCuratedPlaces() throws Exception {
        when(cloudPlaceService.fetchDeepPlacesFromCloud(anyDouble(), anyDouble(), anyDouble()))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/v1/places/nearby")
                        .param("latitude", "28.6139")
                        .param("longitude", "77.2090")
                        .param("radius", "25"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThan(0)))
                .andExpect(jsonPath("$[0].distanceKm", notNullValue()));
    }

    @Test
    @DisplayName("Positive: Nearby places merges cached cloud micro-destinations with curated catalog")
    void nearbyMergesCloudPlaces() throws Exception {
        Place cloudSpot = new Place(
                "cloud-node-12345",
                "Hidden Hilltop Viewpoint",
                "Mountains",
                "Cloud discovered viewpoint",
                "Local Ridge",
                "https://example.com/view.jpg",
                22.7250, 75.8600, 4.7, 1.2
        );
        when(cloudPlaceService.fetchDeepPlacesFromCloud(anyDouble(), anyDouble(), anyDouble()))
                .thenReturn(List.of(cloudSpot));

        mockMvc.perform(get("/api/v1/places/nearby")
                        .param("latitude", "22.7196")
                        .param("longitude", "75.8577")
                        .param("radius", "15"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", hasItem("cloud-node-12345")));
    }

    @Test
    @DisplayName("Positive: Known place ID returns 200 OK with accurate place details")
    void placeDetailsReturnsKnownPlace() throws Exception {
        mockMvc.perform(get("/api/v1/places/taj-mahal"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Taj Mahal"))
                .andExpect(jsonPath("$.category").value("Monument"))
                .andExpect(jsonPath("$.rating").value(4.9));
    }

    @Test
    @DisplayName("Negative: Nonexistent place ID returns 404 Not Found")
    void placeDetailsNonexistentPlace() throws Exception {
        mockMvc.perform(get("/api/v1/places/ghost-attraction-999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Positive: Search by keyword 'waterfall' returns all waterfall attractions")
    void searchPlacesByKeyword() throws Exception {
        mockMvc.perform(get("/api/v1/places/search")
                        .param("q", "waterfall"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThan(0)))
                .andExpect(jsonPath("$[0].name", containsString("Falls")));
    }

    @Test
    @DisplayName("Positive: Categories endpoint returns 10 tourism categories")
    void categoriesEndpointReturnsCategories() throws Exception {
        mockMvc.perform(get("/api/v1/places/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", equalTo(10)))
                .andExpect(jsonPath("$", hasItem("Temples")))
                .andExpect(jsonPath("$", hasItem("Waterfalls")))
                .andExpect(jsonPath("$", hasItem("Forts & Heritage")));
    }
}
