package dev.mb_labs.agrume.domain.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.domain.model.user.User;

import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "academic_unit")
public class AcademicUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AcademicUnitType type;

    @Column(nullable = false)
    private String name;

    @Column(name = "short_name")
    private String shortName;

    @ManyToOne
    @JoinColumn(name = "head_user_id")
    private User head;

    @OneToMany(mappedBy = "academicUnit")
    private Set<Department> departments;

    @OneToMany(mappedBy = "academicUnit")
    private Set<DegreeProgram> degreePrograms;

    public AcademicUnit() {}

    public AcademicUnit(AcademicUnitType type, String name, String shortName, User head, Set<Department> departments, Set<DegreeProgram> degreePrograms) {
        this.type = type;
        this.name = name;
        this.shortName = shortName;
        this.head = head;
        this.departments = departments;
        this.degreePrograms = degreePrograms;
    }

    //getters and setters...

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public AcademicUnitType getType() {
        return type;
    }

    public void setType(AcademicUnitType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public User getHead() {
        return head;
    }

    public void setHead(User head) {
        this.head = head;
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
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
        AcademicUnit that = (AcademicUnit) o;
        return id == that.id && type == that.type && Objects.equals(name, that.name) && Objects.equals(shortName, that.shortName) && Objects.equals(head, that.head) && Objects.equals(departments, that.departments) && Objects.equals(degreePrograms, that.degreePrograms);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, name, shortName, head, departments, degreePrograms);
    }


}