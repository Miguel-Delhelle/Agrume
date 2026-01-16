package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.data.repository.resource.SpaceRepository;
import dev.mb_labs.agrume.domain.model.resource.Space;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SpaceServiceImpl implements SpaceService {

    private final SpaceRepository repository;

    public SpaceServiceImpl(SpaceRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Space> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Space> findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Space save(Space space) {
        return repository.save(space);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }
}