package dev.mb_labs.agrume.data.repository.academic;

import dev.mb_labs.agrume.domain.model.academic.Session;
import dev.mb_labs.agrume.domain.model.academic.SessionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SessionRepository extends JpaRepository<Session, Integer> {

    List<Session> findByCourse_Id(int courseId);

    List<Session> findByType(SessionType type);

    List<Session> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);

    List<Session> findBySpaces_Id(int spaceId);


    @Query("SELECT s FROM Session s JOIN s.spaces sp WHERE sp.id = :spaceId " +
            "AND ((s.startTime < :endTime) AND (s.endTime > :startTime))")
    List<Session> findConflictsInSpace(@Param("spaceId") int spaceId,
                                       @Param("startTime") LocalDateTime startTime,
                                       @Param("endTime") LocalDateTime endTime);
}