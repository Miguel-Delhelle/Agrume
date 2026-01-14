package dev.mb_labs.agrume.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.model.user.User;
import java.util.Set;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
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

    //getters and setters...
}