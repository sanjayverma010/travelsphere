package com.travelsphere.places;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/places")
public class PlaceController {
    @GetMapping("/nearby")
    public List<Place> nearby(
            @RequestParam(required = false) Double latitude,
            @RequestParam(required = false) Double longitude,
            @RequestParam(defaultValue = "25") int radius,
            @RequestParam(required = false) String category) {
        return PlaceCatalog.featured();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Place> get(@PathVariable String id) {
        Optional<Place> place = PlaceCatalog.featured().stream()
                .filter(item -> item.id().equals(id))
                .findFirst();
        return place.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/categories")
    public List<String> categories() {
        return List.of("Monument", "Heritage", "Nature", "Mountain", "Beach", "Temple", "Waterfall");
    }
}
