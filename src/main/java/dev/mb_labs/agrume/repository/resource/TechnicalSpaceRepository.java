package dev.mb_labs.agrume.repository.resource;

import dev.mb_labs.agrume.model.resource.TechnicalSpace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TechnicalSpaceRepository extends JpaRepository<TechnicalSpace, Integer> {

    List<TechnicalSpace> findByRestrictedTrue();
}