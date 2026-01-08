package fr.ico.gestico.Repository;

import fr.ico.gestico.Models.Utilisateurs.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateursRepository extends JpaRepository<Utilisateur, Integer> {

    Optional<Utilisateur> findByMail(String mail);

    boolean existsByMail(String mail);

    List<Utilisateur> findByNomIgnoreCaseContaining(String nom);

    List<Utilisateur> findByPrenomIgnoreCaseContaining(String prenom);


}
