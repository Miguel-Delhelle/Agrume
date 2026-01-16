package dev.mb_labs.agrume.data.repository.resource;

import dev.mb_labs.agrume.domain.model.resource.Building;
import dev.mb_labs.agrume.domain.model.resource.BuildingType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BuildingRepository extends JpaRepository<Building, Integer> {

    Optional<Building> findByCode(String code);

    List<Building> findByCampus_Id(int campusId);

    List<Building> findByType(BuildingType type);

    List<Building> findByYearOfConstructionAfter(int year);
}