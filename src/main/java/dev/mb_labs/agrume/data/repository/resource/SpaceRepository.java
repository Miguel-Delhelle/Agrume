package dev.mb_labs.agrume.data.repository.resource;

import dev.mb_labs.agrume.domain.model.resource.Space;
import dev.mb_labs.agrume.domain.model.resource.SpaceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpaceRepository extends JpaRepository<Space, Integer> {

    List<Space> findByBuilding_Id(int buildingId);

    List<Space> findByBuilding_IdAndFloor(int buildingId, int floor);

    List<Space> findByBuilding_IdAndNumber(int buildingId, int number);

    List<Space> findByType(SpaceType type);
}