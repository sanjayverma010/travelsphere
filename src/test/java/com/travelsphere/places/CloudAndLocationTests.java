package com.travelsphere.places;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CloudAndLocationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CloudPlaceService cloudPlaceService;

    @Autowired
    private IpGeolocationService ipGeolocationService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        cloudPlaceService.clearCache();
        ipGeolocationService.clearCache();
    }

    @Test
    @DisplayName("Positive: CloudPlaceService parses Overpass nodes and ways and deduplicates names")
    void parseOverpassElementsHandlesNodesAndWays() throws Exception {
        String sampleOverpassJson = """
                {
                  "elements": [
                    {
                      "type": "node",
                      "id": 101,
                      "lat": 22.7200,
                      "lon": 75.8600,
                      "tags": { "name": "Secret Stepwell", "historic": "monument" }
                    },
                    {
                      "type": "way",
                      "id": 202,
                      "center": { "lat": 22.7300, "lon": 75.8700 },
                      "tags": { "name": "Ancient Hill Temple", "amenity": "place_of_worship" }
                    },
                    {
                      "type": "node",
                      "id": 303,
                      "lat": 22.7200,
                      "lon": 75.8600,
                      "tags": { "name": "secret stepwell", "historic": "ruins" }
                    }
                  ]
                }
                """;
        JsonNode root = objectMapper.readTree(sampleOverpassJson);
        List<Place> parsed = cloudPlaceService.parseOverpassElements(root, 22.7196, 75.8577);

        assertEquals(2, parsed.size());
        assertEquals("Secret Stepwell", parsed.get(0).name());
        assertEquals("Monument", parsed.get(0).category());
        assertEquals("Ancient Hill Temple", parsed.get(1).name());
        assertEquals("Temples", parsed.get(1).category());
        assertNotNull(parsed.get(0).distanceKm());
    }

    @Test
    @DisplayName("Positive: CloudPlaceService serves subsequent requests from in-memory cache")
    void cloudCacheServesInstantHits() {
        List<Place> seeded = List.of(
                new Place("cloud-1", "Crystal Spring", "Waterfalls", "Hidden spring", "Valley",
                        "https://example.com/a.jpg", 22.7210, 75.8590, 4.8)
        );
        cloudPlaceService.seedCacheForTesting(22.72, 75.86, 15, seeded);

        assertTrue(cloudPlaceService.isRegionCached(22.72, 75.86, 15));
        List<Place> result = cloudPlaceService.fetchDeepPlacesFromCloud(22.7196, 75.8577, 15);
        assertEquals(1, result.size());
        assertEquals("Crystal Spring", result.get(0).name());
        assertEquals(1, cloudPlaceService.getCacheHits());

        // Filter via PlaceCatalog.findNearbyWithCloud respects category filter
        List<Place> onlyWaterfalls = PlaceCatalog.findNearbyWithCloud(22.7196, 75.8577, 15, "Waterfalls", null, cloudPlaceService);
        assertTrue(onlyWaterfalls.stream().anyMatch(p -> p.name().equals("Crystal Spring")));

        List<Place> onlyBeaches = PlaceCatalog.findNearbyWithCloud(22.7196, 75.8577, 15, "Beaches", null, cloudPlaceService);
        assertFalse(onlyBeaches.stream().anyMatch(p -> p.name().equals("Crystal Spring")));
    }

    @Test
    @DisplayName("Positive: IpGeolocationService recognizes local/private IPs and caches lookups")
    void ipGeolocationIdentifiesLocalIpsAndCaches() {
        assertTrue(ipGeolocationService.isLocalOrPrivateIp("127.0.0.1"));
        assertTrue(ipGeolocationService.isLocalOrPrivateIp("0:0:0:0:0:0:0:1"));
        assertTrue(ipGeolocationService.isLocalOrPrivateIp("192.168.1.10"));
        assertFalse(ipGeolocationService.isLocalOrPrivateIp("8.8.8.8"));

        ipGeolocationService.seedCacheForTesting("203.0.113.10",
                new IpGeolocationService.IpGeolocationResult(22.7196, 75.8577, "Indore, Madhya Pradesh", "test-cache"));
        IpGeolocationService.IpGeolocationResult res = ipGeolocationService.lookup("203.0.113.10");
        assertNotNull(res);
        assertEquals("Indore, Madhya Pradesh", res.city());
    }

    @Test
    @DisplayName("Positive: /resolve-location and /cache-stats return valid JSON payloads")
    void resolveLocationAndCacheStatsWork() throws Exception {
        ipGeolocationService.seedCacheForTesting("198.51.100.42",
                new IpGeolocationService.IpGeolocationResult(22.7196, 75.8577, "Indore, Madhya Pradesh", "test-cache"));
        cloudPlaceService.seedCacheForTesting(22.72, 75.86, 25, List.of(
                new Place("cloud-9", "Ralamandal Wildlife Trail", "Wildlife", "Scenic trail", "Indore",
                        "https://example.com/r.jpg", 22.6550, 75.9020, 4.7)
        ));

        mockMvc.perform(get("/api/v1/places/resolve-location")
                        .header("X-Forwarded-For", "198.51.100.42")
                        .param("radius", "25"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.latitude").value(22.7196))
                .andExpect(jsonPath("$.longitude").value(75.8577))
                .andExpect(jsonPath("$.city").value("Indore, Madhya Pradesh"));

        mockMvc.perform(get("/api/v1/places/cache-stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cachedRegions").value(1))
                .andExpect(jsonPath("$.curatedPlacesCount").isNumber());
    }
}
