package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.domain.model.resource.Building;
import java.util.List;
import java.util.Optional;

public interface BuildingService {
    List<Building> findAll();
    Optional<Building> findById(int id);
    Building save(Building building);
    void deleteById(int id);
}