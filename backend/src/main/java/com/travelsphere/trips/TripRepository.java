package com.travelsphere.trips;

import com.travelsphere.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TripRepository extends JpaRepository<Trip, UUID> {

    @Query("SELECT t FROM Trip t WHERE t.user = :user AND t.deletedAt IS NULL ORDER BY t.createdAt DESC")
    Page<Trip> findByUserOrderByCreatedAtDesc(@Param("user") User user, Pageable pageable);

    @Query("SELECT t FROM Trip t WHERE t.id = :id AND t.user = :user AND t.deletedAt IS NULL")
    Optional<Trip> findByIdAndUser(@Param("id") UUID id, @Param("user") User user);

    @Query("SELECT t FROM Trip t WHERE t.deletedAt IS NULL AND t.isPublic = true ORDER BY t.createdAt DESC")
    Page<Trip> findAllPublicTrips(Pageable pageable);
}
