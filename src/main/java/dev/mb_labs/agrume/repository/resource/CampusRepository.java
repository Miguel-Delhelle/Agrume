package dev.mb_labs.agrume.repository.resource;

import dev.mb_labs.agrume.model.resource.Campus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampusRepository extends JpaRepository<Campus,String> {
}
