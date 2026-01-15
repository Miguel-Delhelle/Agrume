package dev.mb_labs.agrume.data.repository.academic;

import dev.mb_labs.agrume.domain.model.academic.AcademicUnit;
import dev.mb_labs.agrume.domain.model.academic.AcademicUnitType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AcademicUnitRepository extends JpaRepository<AcademicUnit, Integer> {

    Optional<AcademicUnit> findByName(String name);

    List<AcademicUnit> findByType(AcademicUnitType type);

    List<AcademicUnit> findByHead_Id(int userId);
}