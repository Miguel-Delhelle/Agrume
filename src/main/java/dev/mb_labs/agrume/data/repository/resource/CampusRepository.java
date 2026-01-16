package dev.mb_labs.agrume.data.repository.resource;

import dev.mb_labs.agrume.domain.model.resource.Campus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampusRepository extends JpaRepository<Campus, Integer> {

    Optional<Campus> findByName(String name);

    List<Campus> findByCity(String city);
}