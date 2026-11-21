package com.travelsphere.reviews;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelsphere.reviews.dto.CreateReviewRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ReviewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Positive: Submit review with 5 stars returns 201 Created")
    void testAddReviewSuccess() throws Exception {
        CreateReviewRequest request = new CreateReviewRequest(5, "Absolutely magnificent", "Must visit in lifetime.");

        mockMvc.perform(post("/api/v1/places/taj-mahal/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.rating").value(5))
                .andExpect(jsonPath("$.data.placeId").value("taj-mahal"));
    }

    @Test
    @DisplayName("Negative: Review with rating 6 (above maximum 5) returns 400 Bad Request")
    void testAddReviewRatingAboveMax() throws Exception {
        CreateReviewRequest request = new CreateReviewRequest(6, "Invalid rating", "Exceeds max.");

        mockMvc.perform(post("/api/v1/places/taj-mahal/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Negative: Review with rating 0 (below minimum 1) returns 400 Bad Request")
    void testAddReviewRatingBelowMin() throws Exception {
        CreateReviewRequest request = new CreateReviewRequest(0, "Invalid rating", "Below min.");

        mockMvc.perform(post("/api/v1/places/taj-mahal/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("Negative: Submit review for nonexistent place returns 404 Not Found")
    void testAddReviewNonexistentPlace() throws Exception {
        CreateReviewRequest request = new CreateReviewRequest(4, "Title", "Good place");

        mockMvc.perform(post("/api/v1/places/nonexistent-place-id/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("not found")));
    }

    @Test
    @DisplayName("Positive: Get reviews for place returns 200 OK")
    void testGetReviewsSuccess() throws Exception {
        mockMvc.perform(get("/api/v1/places/taj-mahal/reviews"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("Negative: Delete nonexistent review returns 404 Not Found")
    void testDeleteNonexistentReview() throws Exception {
        mockMvc.perform(delete("/api/v1/reviews/ghost-review-id"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }
}
