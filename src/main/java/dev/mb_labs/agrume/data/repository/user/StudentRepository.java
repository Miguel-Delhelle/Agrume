package dev.mb_labs.agrume.data.repository.user;

import dev.mb_labs.agrume.domain.model.user.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    Optional<Student> findByEMail(String email);

}