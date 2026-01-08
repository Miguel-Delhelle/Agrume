package fr.ico.gestico.Repository;

import fr.ico.gestico.Models.Buildings.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalleRepository extends JpaRepository<Salle,String> {
}
