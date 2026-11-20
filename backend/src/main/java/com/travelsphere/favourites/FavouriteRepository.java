package com.travelsphere.favourites;

import com.travelsphere.places.Place;
import com.travelsphere.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FavouriteRepository extends JpaRepository<Favourite, Long> {

    Page<Favourite> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);

    boolean existsByUserAndPlace(User user, Place place);

    void deleteByUserAndPlace(User user, Place place);

    Optional<Favourite> findByUserAndPlace(User user, Place place);
}
