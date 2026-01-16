package dev.mb_labs.agrume.domain.service.ParseData;

import dev.mb_labs.agrume.domain.model.academic.*;
import dev.mb_labs.agrume.domain.model.resource.Room;
import dev.mb_labs.agrume.domain.model.resource.Space;
import dev.mb_labs.agrume.domain.model.resource.SpaceType;
import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.data.repository.academic.*;
import dev.mb_labs.agrume.data.repository.resource.RoomRepository;
import dev.mb_labs.agrume.data.repository.user.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class IcsDataToDomainPersist {

    private static final Logger logger = LoggerFactory.getLogger(IcsDataToDomainPersist.class);

    private final UserRepository userRepository;
    private final DegreeProgramRepository degreeProgramRepository;
    private final RoomRepository roomRepository;
    private final CourseRepository courseRepository;
    private final SessionRepository sessionRepository;
    private final AcademicUnitRepository academicUnitRepository;

    public IcsDataToDomainPersist(UserRepository userRepository,
                                  DegreeProgramRepository degreeProgramRepository,
                                  RoomRepository roomRepository,
                                  CourseRepository courseRepository,
                                  SessionRepository sessionRepository,
                                  AcademicUnitRepository academicUnitRepository) {
        this.userRepository = userRepository;
        this.degreeProgramRepository = degreeProgramRepository;
        this.roomRepository = roomRepository;
        this.courseRepository = courseRepository;
        this.sessionRepository = sessionRepository;
        this.academicUnitRepository = academicUnitRepository;
    }

    @Transactional
    public void persist(IcsDataToDomain data) {
        logger.info("Début de la persistance (Stratégie: Global Academic Unit)...");

        // 1. On récupère ou crée l'UNIQUE unité académique
        AcademicUnit globalUnit = getGlobalAcademicUnit();

        // 2. Sauvegarde des Professeurs
        persistUsers(data.getProfessorMap());

        // 3. Sauvegarde des Diplômes (en leur forçant l'unité globale)
        persistDegreePrograms(data.getDegreeProgramMap(), globalUnit);

        // 4. Sauvegarde des Salles
        persistRooms(data.getRoomMap());

        // 5. Sauvegarde des Cours
        persistCourses(data.getCourseMap(), data.getProfessorMap(), data.getDegreeProgramMap());

        // 6. Sauvegarde des Sessions
        persistSessions(data.getSessionSet(), data.getCourseMap(), data.getRoomMap());

        logger.info("Persistance terminée.");
    }

    // --- STRATÉGIE GLOBALE HARDCODÉE ---

    private AcademicUnit getGlobalAcademicUnit() {
        String hardcodedName = "Université de Montpellier";

        // On vérifie si elle existe déjà pour ne pas la recréer à chaque import
        return academicUnitRepository.findAll().stream()
                .filter(u -> hardcodedName.equals(u.getName()))
                .findFirst()
                .orElseGet(() -> {
                    logger.info("Création de l'Unité Académique Globale Hardcodée");
                    AcademicUnit unit = new AcademicUnit();
                    unit.setName(hardcodedName);
                    unit.setShortName("UM");
                    unit.setType(AcademicUnitType.Other); // Type générique
                    return academicUnitRepository.save(unit);
                });
    }

    // --- LE RESTE EST STANDARD ---

    private void persistUsers(Map<String, User> professorMap) {
        for (Map.Entry<String, User> entry : professorMap.entrySet()) {
            String email = entry.getKey();
            User transientUser = entry.getValue();

            Optional<User> existing = userRepository.findByEmail(email);
            if (existing.isPresent()) {
                entry.setValue(existing.get());
            } else {
                entry.setValue(userRepository.save(transientUser));
            }
        }
    }

    private void persistDegreePrograms(Map<String, DegreeProgram> degreeMap, AcademicUnit globalUnit) {
        for (Map.Entry<String, DegreeProgram> entry : degreeMap.entrySet()) {
            DegreeProgram dp = entry.getValue();

            // === HARDCODE : On impose l'unité globale ===
            dp.setAcademicUnit(globalUnit);

            // Gestion des autres champs obligatoires
            if (dp.getType() == null) dp.setType(DegreeProgramType.Master);
            if (dp.getMajor() == null || dp.getMajor().isBlank()) dp.setMajor("Général");

            // Sauvegarde ou Récupération
            List<DegreeProgram> existingList = degreeProgramRepository.findByField(dp.getField());
            if (!existingList.isEmpty()) {
                entry.setValue(existingList.get(0));
            } else {
                entry.setValue(degreeProgramRepository.save(dp));
            }
        }
    }

    private void persistRooms(Map<String, Room> roomMap) {
        for (Map.Entry<String, Room> entry : roomMap.entrySet()) {
            Room r = entry.getValue();
            if (r.getTypeSalle() == null) r.setTypeSalle(SpaceType.Classroom);
            entry.setValue(roomRepository.save(r));
        }
    }

    private void persistCourses(Map<String, Course> courseMap,
                                Map<String, User> managedUsers,
                                Map<String, DegreeProgram> managedDegrees) {
        for (Course course : courseMap.values()) {
            if (course.getProfessor() != null) {
                User managedProf = managedUsers.get(course.getProfessor().getEMail());
                if (managedProf != null) course.setProfessor(managedProf);
            }
            if (course.getDegreeProgram() != null) {
                DegreeProgram managedDegree = managedDegrees.get(course.getDegreeProgram().getField());
                if (managedDegree != null) course.setDegreeProgram(managedDegree);
            }
            courseRepository.save(course);
        }
    }

    private void persistSessions(Set<Session> sessionSet,
                                 Map<String, Course> managedCourses,
                                 Map<String, Room> managedRooms) {
        for (Session session : sessionSet) {
            if (session.getCourse() != null) {
                Course managedCourse = managedCourses.get(session.getCourse().getCode());
                if (managedCourse != null) session.setCourse(managedCourse);
            }

            Set<Space> managedSpaces = new HashSet<>();
            if (session.getSpaces() != null) {
                for (Space space : session.getSpaces()) {
                    if (space instanceof Room room) {
                        Room managedRoom = managedRooms.get(room.getNote());
                        managedSpaces.add(Objects.requireNonNullElse(managedRoom, space));
                    }
                }
            }
            session.setSpaces(managedSpaces);
        }
        sessionRepository.saveAll(sessionSet);
    }
}