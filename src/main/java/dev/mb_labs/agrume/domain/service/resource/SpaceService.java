package dev.mb_labs.agrume.domain.service.resource;

import dev.mb_labs.agrume.domain.model.resource.Space;
import java.util.List;
import java.util.Optional;

public interface SpaceService {
    List<Space> findAll();
    Optional<Space> findById(int id);
    Space save(Space space);
    void deleteById(int id);
}