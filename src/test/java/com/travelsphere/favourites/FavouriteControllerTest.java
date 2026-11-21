package com.travelsphere.favourites;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travelsphere.favourites.dto.AddFavouriteRequest;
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
public class FavouriteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Positive: Add destination to favourites returns 201 Created")
    void testAddFavouriteSuccess() throws Exception {
        AddFavouriteRequest request = new AddFavouriteRequest("qutub-minar");

        mockMvc.perform(post("/api/v1/favourites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.place.id").value("qutub-minar"));
    }

    @Test
    @DisplayName("Negative: Add nonexistent destination returns 404 Not Found")
    void testAddFavouriteNonexistentPlace() throws Exception {
        AddFavouriteRequest request = new AddFavouriteRequest("place-that-does-not-exist-999");

        mockMvc.perform(post("/api/v1/favourites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("not found")));
    }

    @Test
    @DisplayName("Negative: Add duplicate destination to favourites returns 400 Bad Request")
    void testAddFavouriteDuplicate() throws Exception {
        AddFavouriteRequest request = new AddFavouriteRequest("india-gate");
        // First add
        mockMvc.perform(post("/api/v1/favourites")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        // Duplicate attempt
        mockMvc.perform(post("/api/v1/favourites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message", containsString("already in favourites")));
    }

    @Test
    @DisplayName("Positive: List favourites returns 200 OK")
    void testListFavouritesSuccess() throws Exception {
        mockMvc.perform(get("/api/v1/favourites"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("Negative: Delete nonexistent favourite returns 404 Not Found")
    void testDeleteNonexistentFavourite() throws Exception {
        mockMvc.perform(delete("/api/v1/favourites/ghost-place-id"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }
}
