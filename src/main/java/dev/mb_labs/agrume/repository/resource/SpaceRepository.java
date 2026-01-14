package dev.mb_labs.agrume.repository.resource;

import dev.mb_labs.agrume.model.resource.Space;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpaceRepository extends JpaRepository<Space,String> {
}
