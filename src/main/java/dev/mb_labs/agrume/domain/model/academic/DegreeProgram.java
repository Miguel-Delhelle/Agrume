package dev.mb_labs.agrume.domain.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.domain.model.user.User;

import java.util.Objects;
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

    public DegreeProgram(String field) {
        this.field = field;
    }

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

    public void addCourse(Course course){
        this.courses.add(course);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DegreeProgram that = (DegreeProgram) o;
        return id == that.id && Objects.equals(field, that.field) && type == that.type && Objects.equals(major, that.major) && Objects.equals(specialization, that.specialization) && Objects.equals(academicUnit, that.academicUnit) && Objects.equals(director, that.director) && Objects.equals(courses, that.courses) && Objects.equals(departments, that.departments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, field, type, major, specialization, academicUnit, director, courses, departments);
    }

    @Override
    public String toString() {
        return "DegreeProgram{" +
                "id=" + id +
                ", field='" + field + '\'' +
                ", type=" + type +
                ", major='" + major + '\'' +
                ", specialization='" + specialization + '\'' +
                ", academicUnit=" + academicUnit +
                ", director=" + director +
                ", courses=" + courses +
                ", departments=" + departments +
                '}';
    }
}