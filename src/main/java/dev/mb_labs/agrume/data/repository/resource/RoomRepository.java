package dev.mb_labs.agrume.data.repository.resource;

import dev.mb_labs.agrume.domain.model.resource.Room;
import dev.mb_labs.agrume.domain.model.resource.SpaceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {

    List<Room> findByWheelchairAccessTrue();

    List<Room> findByCapacityGreaterThanEqual(int minCapacity);

    List<Room> findByType(SpaceType type);

    List<Room> findByBuilding_Id(int buildingId);
}