package dev.mb_labs.agrume.domain.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.domain.model.user.User;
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
}