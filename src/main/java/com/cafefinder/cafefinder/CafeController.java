package com.cafefinder.cafefinder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cafes")
public class CafeController {

    @Autowired
    private CafeService cafeService;

    // GET all cafes
    @GetMapping
    public List<Cafe> getAllCafes() {
        return cafeService.getAllCafes();
    }

    // GET cafe by id
    @GetMapping("/{id}")
    public Cafe getCafeById(@PathVariable Long id) {
        return cafeService.getCafeById(id);
    }

    // POST - add new cafe
    @PostMapping
    public Cafe addCafe(@RequestBody Cafe cafe) {
        return cafeService.addCafe(cafe);
    }

    // PUT - update cafe
    @PutMapping("/{id}")
    public Cafe updateCafe(@PathVariable Long id, @RequestBody Cafe cafe) {
        return cafeService.updateCafe(id, cafe);
    }

    // DELETE - delete cafe
    @DeleteMapping("/{id}")
    public String deleteCafe(@PathVariable Long id) {
        cafeService.deleteCafe(id);
        return "Cafe deleted successfully!";
    }

    // SEARCH by location
    @GetMapping("/search/location")
    public List<Cafe> searchByLocation(@RequestParam String location) {
        return cafeService.searchByLocation(location);
    }

    // FILTER by rating
    @GetMapping("/search/rating")
    public List<Cafe> filterByRating(@RequestParam double rating) {
        return cafeService.filterByRating(rating);
    }

    // SEARCH by name
    @GetMapping("/search/name")
    public List<Cafe> searchByName(@RequestParam String name) {
        return cafeService.searchByName(name);
    }
}