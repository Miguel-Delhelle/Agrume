package dev.mb_labs.agrume.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.model.user.User;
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

    public DegreeProgram() {}

    //getters and setters...
}