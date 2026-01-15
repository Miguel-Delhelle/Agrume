package dev.mb_labs.agrume.data.repository.academic;

import dev.mb_labs.agrume.domain.model.academic.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    Optional<Course> findByCode(String code);

    List<Course> findByDegreeProgram_Id(int degreeProgramId);

    List<Course> findByProfessor_Id(int professorId);


    List<Course> findByDepartments_Id(int departmentId);

    List<Course> findByNameContainingIgnoreCase(String name);
}