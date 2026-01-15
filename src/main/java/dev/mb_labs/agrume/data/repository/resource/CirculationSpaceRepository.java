package dev.mb_labs.agrume.data.repository.resource;

import dev.mb_labs.agrume.domain.model.resource.CirculationSpace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CirculationSpaceRepository extends JpaRepository<CirculationSpace, Integer> {

    List<CirculationSpace> findBySurfaceAreaGreaterThan(double minArea);
}