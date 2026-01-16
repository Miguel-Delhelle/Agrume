package dev.mb_labs.agrume.domain.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.domain.model.user.User;

import java.util.Objects;
import java.util.Set;

@Entity
public class Course implements Comparable<Course>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column//(nullable = false)
    private String name;

    @Column(nullable = false)
    private String code;

    @ManyToOne
    @JoinColumn(name = "degree_program_id")
    private DegreeProgram degreeProgram;

    @ManyToOne
    @JoinColumn(name = "professor_user_id")
    private User professor;

    @ManyToMany(mappedBy = "courses")
    private Set<Department> departments;

    @OneToMany(mappedBy = "course")
    private Set<Session> sessions;

    public Course() {}

    public Course(String name, String code, DegreeProgram degreeProgram, User professor) {
        this.name = name;
        this.code = code;
        this.degreeProgram = degreeProgram;
        this.professor = professor;
    }

    public Course(String name, String code, DegreeProgram degreeProgram, User professor, Set<Department> departments, Set<Session> sessions) {
        this.name = name;
        this.code = code;
        this.degreeProgram = degreeProgram;
        this.professor = professor;
        this.departments = departments;
        this.sessions = sessions;
    }

    //getters and setters...

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public DegreeProgram getDegreeProgram() {
        return degreeProgram;
    }

    public void setDegreeProgram(DegreeProgram degreeProgram) {
        this.degreeProgram = degreeProgram;
    }

    public User getProfessor() {
        return professor;
    }

    public void setProfessor(User professor) {
        this.professor = professor;
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    public Set<Session> getSessions() {
        return sessions;
    }

    public void setSessions(Set<Session> sessions) {
        this.sessions = sessions;
    }

    public void addSession(Session session){
        this.sessions.add(session);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return id == course.id && Objects.equals(name, course.name) && Objects.equals(code, course.code) && Objects.equals(degreeProgram, course.degreeProgram) && Objects.equals(professor, course.professor) && Objects.equals(departments, course.departments) && Objects.equals(sessions, course.sessions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, code, degreeProgram, professor, departments, sessions);
    }

    @Override
    public int compareTo(Course o) {
        return 0;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", degreeProgram=" + degreeProgram +
                ", professor=" + professor +
                ", departments=" + departments +
                ", sessions=" + sessions +
                '}';
    }
}