package com.travelsphere.favourites;

import com.travelsphere.common.exception.ForbiddenException;
import com.travelsphere.common.exception.ResourceNotFoundException;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceRepository;
import com.travelsphere.user.User;
import com.travelsphere.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class FavouriteService {

    private final FavouriteRepository favouriteRepository;
    private final UserRepository userRepository;
    private final PlaceRepository placeRepository;

    @Transactional(readOnly = true)
    public Page<Favourite> listFavourites(UUID userId, Pageable pageable) {
        User user = findUser(userId);
        return favouriteRepository.findByUserOrderByCreatedAtDesc(user, pageable);
    }

    @Transactional
    public Favourite addFavourite(UUID userId, UUID placeId) {
        User user = findUser(userId);
        Place place = findPlace(placeId);

        if (favouriteRepository.existsByUserAndPlace(user, place)) {
            log.debug("Favourite already exists for user {} and place {}", userId, placeId);
            return favouriteRepository.findByUserAndPlace(user, place)
                    .orElseThrow(() -> new ResourceNotFoundException("Favourite", "user+place", userId + "+" + placeId));
        }

        Favourite favourite = Favourite.builder()
                .user(user)
                .place(place)
                .build();

        log.info("User {} added place {} to favourites", userId, placeId);
        return favouriteRepository.save(favourite);
    }

    @Transactional
    public void removeFavourite(UUID requestingUserId, UUID ownerId, UUID placeId) {
        if (!requestingUserId.equals(ownerId)) {
            throw new ForbiddenException("You are not allowed to modify another user's favourites");
        }

        User user = findUser(ownerId);
        Place place = findPlace(placeId);

        if (!favouriteRepository.existsByUserAndPlace(user, place)) {
            throw new ResourceNotFoundException("Favourite", "place", placeId);
        }

        favouriteRepository.deleteByUserAndPlace(user, place);
        log.info("User {} removed place {} from favourites", ownerId, placeId);
    }

    private User findUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
    }

    private Place findPlace(UUID placeId) {
        return placeRepository.findById(placeId)
                .orElseThrow(() -> new ResourceNotFoundException("Place", "id", placeId));
    }
}
