package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.domain.model.resource.Campus;

import java.util.List;
import java.util.Optional;

public interface CampusService {

    List<Campus> getAll();
    Campus createCampus(String name, String city);
    Campus getById(int id);
    Optional<Campus> findById(int id);
    List<Campus> findAll();
    Campus save(Campus campus);
    void deleteById(int id);
}