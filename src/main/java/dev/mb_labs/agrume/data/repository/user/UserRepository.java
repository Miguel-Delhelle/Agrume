package dev.mb_labs.agrume.data.repository.user;

import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.domain.model.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEMail(String email);

    boolean existsByEMail(String email);

    List<User> findByRole(Role role);

    List<User> findByLastNameContainingIgnoreCase(String lastName);

    List<User> findByFirstNameContainingIgnoreCase(String firstName);

    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);




}
