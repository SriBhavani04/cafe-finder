package com.cafefinder.cafefinder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CafeService {

    @Autowired
    private CafeRepository cafeRepository;

    // Get all cafes
    public List<Cafe> getAllCafes() {
        return cafeRepository.findAll();
    }

    // Get cafe by id
    public Cafe getCafeById(Long id) {
        return cafeRepository.findById(id).orElse(null);
    }

    // Add new cafe
    public Cafe addCafe(Cafe cafe) {
        return cafeRepository.save(cafe);
    }

    // Update cafe
    public Cafe updateCafe(Long id, Cafe cafeDetails) {
        Cafe cafe = cafeRepository.findById(id).orElse(null);
        if (cafe != null) {
            cafe.setName(cafeDetails.getName());
            cafe.setLocation(cafeDetails.getLocation());
            cafe.setRating(cafeDetails.getRating());
            cafe.setTimings(cafeDetails.getTimings());
            cafe.setDescription(cafeDetails.getDescription());
            return cafeRepository.save(cafe);
        }
        return null;
    }

    // Delete cafe
    public void deleteCafe(Long id) {
        cafeRepository.deleteById(id);
    }

    // Search by location
    public List<Cafe> searchByLocation(String location) {
        return cafeRepository.findByLocationContainingIgnoreCase(location);
    }

    // Filter by minimum rating
    public List<Cafe> filterByRating(double rating) {
        return cafeRepository.findByRatingGreaterThanEqual(rating);
    }

    // Search by name
    public List<Cafe> searchByName(String name) {
        return cafeRepository.findByNameContainingIgnoreCase(name);
    }
}