package dev.mb_labs.agrume.domain.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.domain.model.user.User;
import java.util.Set;

@Entity
@Table(name = "degree_program")
public class DegreeProgram {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String field;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DegreeProgramType type;

    @Column(nullable = false)
    private String major;

    private String specialization;

    @ManyToOne
    @JoinColumn(name = "academic_unit_id", nullable = false)
    private AcademicUnit academicUnit;

    @ManyToOne
    @JoinColumn(name = "director_user_id")
    private User director;

    @OneToMany(mappedBy = "degreeProgram")
    private Set<Course> courses;

    @ManyToMany(mappedBy = "degreePrograms")
    private Set<Department> departments;



    public DegreeProgram() {}


    //getters and setters...

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public DegreeProgramType getType() {
        return type;
    }

    public void setType(DegreeProgramType type) {
        this.type = type;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public AcademicUnit getAcademicUnit() {
        return academicUnit;
    }

    public void setAcademicUnit(AcademicUnit academicUnit) {
        this.academicUnit = academicUnit;
    }

    public User getDirector() {
        return director;
    }

    public void setDirector(User director) {
        this.director = director;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }
}