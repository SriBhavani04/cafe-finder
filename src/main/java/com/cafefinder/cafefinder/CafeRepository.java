package com.cafefinder.cafefinder;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CafeRepository extends JpaRepository<Cafe, Long> {

    // Search cafes by location (ignore uppercase/lowercase)
    List<Cafe> findByLocationContainingIgnoreCase(String location);

    // Filter cafes by minimum rating
    List<Cafe> findByRatingGreaterThanEqual(double rating);

    // Search by name
    List<Cafe> findByNameContainingIgnoreCase(String name);
}
