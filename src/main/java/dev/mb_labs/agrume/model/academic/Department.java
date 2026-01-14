package dev.mb_labs.agrume.model.academic;

import dev.mb_labs.agrume.model.resource.Building;
import jakarta.persistence.*;
import dev.mb_labs.agrume.model.user.User;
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
            name = "department_building", //fixed typo from "departement_building"
            joinColumns = @JoinColumn(name = "department_id"),
            inverseJoinColumns = @JoinColumn(name = "building_id")
    )
    private Set<Building> buildings;

    public Department() {}

    //getters and setters...
}