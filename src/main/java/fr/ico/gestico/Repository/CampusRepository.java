package fr.ico.gestico.Repository;

import fr.ico.gestico.Models.Buildings.Campus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampusRepository extends JpaRepository<Campus,String> {
}
