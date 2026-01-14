package dev.mb_labs.agrume.repository.user;

import dev.mb_labs.agrume.model.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByMail(String mail);

    boolean existsByMail(String mail);

    List<User> findByNomIgnoreCaseContaining(String nom);

    List<User> findByPrenomIgnoreCaseContaining(String prenom);


}
