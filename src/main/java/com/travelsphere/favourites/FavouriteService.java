package com.travelsphere.favourites;

import com.travelsphere.common.BadRequestException;
import com.travelsphere.common.ResourceNotFoundException;
import com.travelsphere.favourites.dto.FavouriteDto;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FavouriteService {

    // email -> list of favourites
    private final Map<String, List<FavouriteDto>> userFavourites = new ConcurrentHashMap<>();

    public FavouriteDto addFavourite(String userEmail, String placeId) {
        Place place = PlaceCatalog.all().stream()
                .filter(p -> p.id().equalsIgnoreCase(placeId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Place with ID " + placeId + " not found"));

        List<FavouriteDto> list = userFavourites.computeIfAbsent(userEmail.toLowerCase(), k -> Collections.synchronizedList(new ArrayList<>()));

        boolean exists = list.stream().anyMatch(f -> f.getPlace().id().equalsIgnoreCase(placeId));
        if (exists) {
            throw new BadRequestException("Place is already in favourites");
        }

        FavouriteDto fav = new FavouriteDto(UUID.randomUUID().toString(), userEmail.toLowerCase(), place, Instant.now());
        list.add(fav);
        return fav;
    }

    public List<FavouriteDto> getFavourites(String userEmail) {
        List<FavouriteDto> list = userFavourites.get(userEmail.toLowerCase());
        return list != null ? new ArrayList<>(list) : Collections.emptyList();
    }

    public void removeFavourite(String userEmail, String placeId) {
        List<FavouriteDto> list = userFavourites.get(userEmail.toLowerCase());
        if (list == null || !list.removeIf(f -> f.getPlace().id().equalsIgnoreCase(placeId))) {
            throw new ResourceNotFoundException("Favourite not found for place: " + placeId);
        }
    }
}
