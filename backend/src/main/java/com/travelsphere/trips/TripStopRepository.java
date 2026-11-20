package com.travelsphere.trips;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripStopRepository extends JpaRepository<TripStop, Long> {

    List<TripStop> findByTripOrderByStopOrder(Trip trip);

    @Modifying
    @Query("DELETE FROM TripStop ts WHERE ts.trip = :trip AND ts.id = :id")
    void deleteByTripAndId(@Param("trip") Trip trip, @Param("id") Long id);

    @Query("SELECT COUNT(ts) FROM TripStop ts WHERE ts.trip = :trip")
    long countByTrip(@Param("trip") Trip trip);
}
