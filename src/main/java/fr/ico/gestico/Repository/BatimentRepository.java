package fr.ico.gestico.Repository;

import fr.ico.gestico.Models.Buildings.Batiment;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BatimentRepository extends JpaRepository<Batiment,String> {
}
