package dev.mb_labs.agrume.data.repository.academic;

import dev.mb_labs.agrume.domain.model.academic.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    Optional<Department> findByName(String name);

    List<Department> findByAcademicUnit_Id(int academicUnitId);

    List<Department> findByHead_Id(int userId);

    List<Department> findByNameContainingIgnoreCase(String keyword);
}