package dev.mb_labs.agrume.data.repository.academic;

import dev.mb_labs.agrume.domain.model.academic.DegreeProgram;
import dev.mb_labs.agrume.domain.model.academic.DegreeProgramType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DegreeProgramRepository extends JpaRepository<DegreeProgram, Integer> {

    List<DegreeProgram> findByType(DegreeProgramType type);

    List<DegreeProgram> findByField(String field);

    List<DegreeProgram> findByAcademicUnit_Id(int academicUnitId);

    List<DegreeProgram> findByDirector_Id(int userId);
}