package dev.mb_labs.agrume.domain.service.ParseData;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import dev.mb_labs.agrume.domain.model.academic.*;
import dev.mb_labs.agrume.domain.model.resource.Room;
import dev.mb_labs.agrume.domain.model.resource.Space;
import dev.mb_labs.agrume.domain.model.user.Role;
import dev.mb_labs.agrume.domain.model.user.User;
import dev.mb_labs.agrume.domain.service.ParseData.IcsData.IcsData;
import dev.mb_labs.agrume.domain.service.user.UserService;
import dev.mb_labs.agrume.domain.service.user.UserServiceImpl;

import java.time.LocalDateTime;
import java.util.*;

public class IcsDataToDomain {

    private Set<Session> sessionSet = new HashSet<Session>();
    private Map<String, Course> courseMap = new HashMap<String,Course>();
    private Map<String, User> professorMap = new HashMap<String,User>();
    private Map<String, Room> roomMap = new HashMap<String,Room>();
    private Map<String, DegreeProgram> degreeProgramMap = new HashMap<String,DegreeProgram>();
    //private Map<String, Building> buildingMap = new HashMap<String,Building>();
    private UserService userService;

    private String mailDomain;

    public IcsDataToDomain(Collection<IcsData> icsData, UserServiceImpl userService, String mailDomain){
        this.userService = userService;
        this.mailDomain = mailDomain;
        this.init(icsData);
    }

    private void init(Collection<IcsData> icsDatas){
        List<IcsData> icsDataList = icsDatas.stream().toList();
        for (IcsData icsLine: icsDataList){
            LocalDateTime endDate = icsLine.getEnd().toLocalDateTime();
            LocalDateTime startDate = icsLine.getStart().toLocalDateTime();
            String codeUE = icsLine.getCodeUE().toUpperCase();
            String salleDeCours = icsLine.getLocation().toUpperCase();
            List<String> parcours = icsLine.getDescription().getParcours();
            List<String> nomEnseignant = icsLine.getDescription().getNomEnseignant();
            String nomUe = icsLine.getDescription().getNomUe();

            orchestrateInit(endDate,startDate,codeUE,salleDeCours,parcours,nomEnseignant,nomUe);
        }
    }

    private void orchestrateInit(LocalDateTime endDate,
                                 LocalDateTime startDate,
                                 String codeUE,
                                 String salleDeCours,
                                 List<String> parcours,
                                 List<String> nomEnseignant,
                                 String nomUE){
        List<String> cleanTeacher = normalizeTeachers(nomEnseignant);
        if (parcours.isEmpty()) parcours.add("INCONNU");
        if (cleanTeacher.isEmpty())cleanTeacher.add("INCONNU");
        updateTeacher(cleanTeacher);
        updateDegreeProgram(parcours);
        Room room = updateSpace(salleDeCours);
        Course cours = updateCourse(nomUE,codeUE,parcours.get(0),cleanTeacher.get(0));
        updateSession(startDate,endDate,cours,room);
    }

    //TODO VRAIMENT REVENIR sUR LES CONTRAINTES D'UNITE 1-1
    private void updateSession(LocalDateTime startDate,LocalDateTime endDate,Course cours, Space spaces){
        Set<Space> spaceSet = new HashSet<>();
        spaceSet.add(spaces);
        sessionSet.add(new Session(SessionType.Lab,startDate,endDate,cours,spaceSet));
    }


    private void updateTeacher(List<String> enseignantList){
        for (String str:enseignantList){
            String[] parts = str.split(" ");
            String mail;
            String lastname;
            String firstname;
            if (parts.length > 1) {
                mail = parts[0]+"."+parts[1]+"@"+mailDomain;
                lastname = parts[0];
                firstname = parts[1];
            }else {
                mail = parts[0]+"@"+mailDomain;
                lastname = parts[0];
                firstname = "";
            }

            this.professorMap.computeIfAbsent(lastname, k->{
                return this.userService.createUser(Role.Professor,lastname,firstname,mail,"k76");
            });
        }
    }

    //TODO DIRE A MEHDI QUE JE SUIS PAS SUR DU MODEL ManyToOne pour les professeurs.
    private Course updateCourse(String name, String code,String degreeProgram, String professor){
        DegreeProgram degree = this.degreeProgramMap.computeIfAbsent(degreeProgram, k->{
            DegreeProgram degreeProgram1 = new DegreeProgram();
            degreeProgram1.setType(DegreeProgramType.Master);
            degreeProgram1.setField(k);
            return degreeProgram1;
        });
        User professorInst;
        if (this.professorMap.containsKey(professor)){
            professorInst = this.professorMap.get(professor);
        }else {
            List<String> str = new ArrayList<>();
            str.add(professor);
            updateTeacher(str);
            professorInst = this.professorMap.get(professor);
        }

        //TODO PAS SUR NON PLUS DU 1 - 1 sur degree Course
        Course courseAdd = new Course(name, code, degree, professorInst);
        this.courseMap.putIfAbsent(code,courseAdd);

        return this.courseMap.get(code);
    }


    private Room updateSpace(String salleCours){
        Room roomAdd= new Room();
        roomAdd.setNote(salleCours);
        this.roomMap.putIfAbsent(salleCours,roomAdd);
        return this.roomMap.get(salleCours);
    }

    private void updateDegreeProgram(List<String> degreeProgramList){
        for (String str:degreeProgramList){
            DegreeProgram degreeProgram = new DegreeProgram(str);
            this.degreeProgramMap.putIfAbsent(str,degreeProgram);
        }
    }

    public Set<Session> getSessionSet() {
        return sessionSet;
    }
    public Map<String, Course> getCourseMap() {
        return courseMap;
    }
    public Map<String, User> getProfessorMap() {
        return professorMap;
    }
    public Map<String, Room> getRoomMap() {
        return roomMap;
    }
    public Map<String, DegreeProgram> getDegreeProgramMap() {
        return degreeProgramMap;
    }
    public UserService getUserService() {
        return userService;
    }
    public String getMailDomain() {
        return mailDomain;
    }

    //GENERATED BY GEMINI 3 PRO, Student Edition
    // Large Language Model of Google
    // California, United-States of America
    // Supervised by Delhelle Miguel, student, and author of that project.
    private List<String> normalizeTeachers(List<String> rawList) {
        List<String> filtered = new ArrayList<>();

        // Etape 0: Pré-split (Au cas où "NOM PRENOM" arrive en une seule string)
        List<String> atoms = new ArrayList<>();
        for (String s : rawList) {
            if (s == null) continue;
            // On splitte les espaces maintenant pour être sûr d'avoir des unités
            String[] parts = s.trim().split("\\s+");
            Collections.addAll(atoms, parts);
        }

        // Etape 1 : Filtrage du bruit
        for (String clean : atoms) {
            // J'ai baissé la limite à 2 char pour accepter "LI", "WU", "SY"
            if (clean.length() < 2) continue;
            if (clean.contains("VALID")) continue;
            filtered.add(clean);
        }

        List<String> result = new ArrayList<>();

        // Etape 2 : Reconstruction intelligente
        for (int i = 0; i < filtered.size(); i++) {
            String current = filtered.get(i);

            // Si c'est le dernier élément (impair), on le prend tout seul
            if (i == filtered.size() - 1) {
                result.add(current);
                break;
            }

            String next = filtered.get(i+1);

            // Heuristique simple : Si on a deux mots, on suppose que c'est une paire
            // On trie pour la consistance (AGIN ALBERT vs ALBERT AGIN)
            if (current.compareTo(next) < 0) {
                result.add(current + " " + next);
            } else {
                result.add(next + " " + current);
            }

            // On saute le prochain puisqu'on vient de l'utiliser
            i++;
        }

        return result;
    }

    @Override
    public String toString() {
        try {
            // 1. On prépare une "Vue" simplifiée pour éviter les boucles infinies des entités
            // On ne garde que les clés (ce qui est pertinent pour vérifier le parsing)
            Map<String, Object> debugView = new LinkedHashMap<>();

            debugView.put("stats", Map.of(
                    "sessionsCount", sessionSet.size(),
                    "coursesCount", courseMap.size(),
                    "professorsCount", professorMap.size(),
                    "roomsCount", roomMap.size(),
                    "degreeProgramsCount", degreeProgramMap.size()
            ));

            // On affiche les listes de clés (Codes, Emails, Salles)
            debugView.put("coursesCodes", courseMap.keySet());
            debugView.put("professorsEmails", professorMap.keySet());
            debugView.put("roomsNames", roomMap.keySet());
            debugView.put("degreePrograms", degreeProgramMap.keySet());

            // Pour les sessions, on affiche un résumé simplifié (Type + Date)
            debugView.put("sessionsSample", sessionSet.stream()
                    .limit(5) // On limite à 5 pour ne pas spammer le terminal
                    .map(s -> s.getType() + " @ " + s.getStartTime())
                    .toList());

            // 2. On sérialise en JSON avec Jackson
            return new ObjectMapper()
                    .registerModule(new JavaTimeModule()) // Pour gérer LocalDateTime
                    .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(debugView);

        } catch (Exception e) {
            // Fallback au cas où ça plante, pour ne pas casser le débuggeur
            return "{\"error\": \"JSON Serialization failed: " + e.getMessage() + "\"}";
        }
    }
}
