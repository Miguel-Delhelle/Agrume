package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.data.repository.resource.BuildingRepository;
import dev.mb_labs.agrume.domain.model.resource.Building;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BuildingServiceImpl implements BuildingService {

    private final BuildingRepository repository;

    public BuildingServiceImpl(BuildingRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Building> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Building> findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Building save(Building building) {
        return repository.save(building);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }
}