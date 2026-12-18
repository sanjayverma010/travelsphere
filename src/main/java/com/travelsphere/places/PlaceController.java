package com.travelsphere.places;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/places")
public class PlaceController {

    private final CloudPlaceService cloudPlaceService;

    public PlaceController(CloudPlaceService cloudPlaceService) {
        this.cloudPlaceService = cloudPlaceService;
    }

    @GetMapping("/nearby")
    public List<Place> nearby(
            @RequestParam(required = false) Double latitude,
            @RequestParam(required = false) Double longitude,
            @RequestParam(defaultValue = "1000") double radius,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search) {
        return PlaceCatalog.findNearbyWithCloud(latitude, longitude, radius, category, search, cloudPlaceService);
    }

    @GetMapping("/search")
    public List<Place> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Double latitude,
            @RequestParam(required = false) Double longitude,
            @RequestParam(defaultValue = "1000") double radius,
            @RequestParam(required = false) String category) {
        return PlaceCatalog.findNearby(latitude, longitude, radius, category, q);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Place> get(@PathVariable String id) {
        Optional<Place> place = PlaceCatalog.all().stream()
                .filter(item -> item.id().equalsIgnoreCase(id))
                .findFirst();
        return place.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/categories")
    public List<String> categories() {
        return List.of(
                "All",
                "Monument",
                "Forts & Heritage",
                "Temples",
                "Waterfalls",
                "Lakes & Rivers",
                "Mountains",
                "Beaches",
                "Wildlife",
                "Adventure"
        );
    }
}
