package dev.mb_labs.agrume.domain.model.academic;

import dev.mb_labs.agrume.domain.model.resource.Building;
import jakarta.persistence.*;
import dev.mb_labs.agrume.domain.model.user.User;

import java.util.Objects;
import java.util.Set;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(name = "staff_count")
    private Integer staffCount;

    @ManyToOne
    @JoinColumn(name = "academic_unit_id")
    private AcademicUnit academicUnit;

    @ManyToOne
    @JoinColumn(name = "head_user_id")
    private User head;

    @ManyToMany
    @JoinTable(
            name = "department_course",
            joinColumns = @JoinColumn(name = "department_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses;

    @ManyToMany
    @JoinTable(
            name = "department_building", //fixed typo response "departement_building"
            joinColumns = @JoinColumn(name = "department_id"),
            inverseJoinColumns = @JoinColumn(name = "building_id")
    )
    private Set<Building> buildings;


    @ManyToMany
    @JoinTable(
            name = "department_degree_program",
            joinColumns = @JoinColumn(name = "department_id"),
            inverseJoinColumns = @JoinColumn(name = "degree_program_id")
    )
    private Set<DegreeProgram> degreePrograms;



    public Department() {}

    public Department(String name, Integer staffCount, AcademicUnit academicUnit, User head, Set<Course> courses, Set<Building> buildings, Set<DegreeProgram> degreePrograms) {
        this.name = name;
        this.staffCount = staffCount;
        this.academicUnit = academicUnit;
        this.head = head;
        this.courses = courses;
        this.buildings = buildings;
        this.degreePrograms = degreePrograms;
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

    public Integer getStaffCount() {
        return staffCount;
    }

    public void setStaffCount(Integer staffCount) {
        this.staffCount = staffCount;
    }

    public AcademicUnit getAcademicUnit() {
        return academicUnit;
    }

    public void setAcademicUnit(AcademicUnit academicUnit) {
        this.academicUnit = academicUnit;
    }

    public User getHead() {
        return head;
    }

    public void setHead(User head) {
        this.head = head;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    public Set<Building> getBuildings() {
        return buildings;
    }

    public void setBuildings(Set<Building> buildings) {
        this.buildings = buildings;
    }

    public Set<DegreeProgram> getDegreePrograms() {
        return degreePrograms;
    }

    public void setDegreePrograms(Set<DegreeProgram> degreePrograms) {
        this.degreePrograms = degreePrograms;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return id == that.id && Objects.equals(name, that.name) && Objects.equals(staffCount, that.staffCount) && Objects.equals(academicUnit, that.academicUnit) && Objects.equals(head, that.head) && Objects.equals(courses, that.courses) && Objects.equals(buildings, that.buildings) && Objects.equals(degreePrograms, that.degreePrograms);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, staffCount, academicUnit, head, courses, buildings, degreePrograms);
    }
}