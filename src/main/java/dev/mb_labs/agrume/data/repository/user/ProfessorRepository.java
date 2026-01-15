package dev.mb_labs.agrume.data.repository.user;

import dev.mb_labs.agrume.domain.model.user.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Integer> {

    Optional<Professor> findByEMail(String email);

    List<Professor> findByCoursesTaught_Id(int courseId);

}