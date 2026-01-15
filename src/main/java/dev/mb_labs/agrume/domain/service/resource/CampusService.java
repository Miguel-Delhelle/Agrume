package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.domain.model.resource.Campus;

import java.util.List;
import java.util.Optional;

public interface CampusService {

    // --- Your Existing Methods (Unchanged) ---
    List<Campus> getAll();
    Campus createCampus(String name, String city);
    Campus getById(int id);

    // --- New Methods for Web Controller Compatibility ---

    // Returns Optional (Standard for checking existence safely in Controllers)
    Optional<Campus> findById(int id);

    // Standard JPA findAll (Redundant with getAll, but aligns with standard naming)
    List<Campus> findAll();

    // Saves or Updates a campus
    Campus save(Campus campus);

    // Deletes a campus by ID
    void deleteById(int id);
}