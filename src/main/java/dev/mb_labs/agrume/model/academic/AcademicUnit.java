package dev.mb_labs.agrume.model.academic;

import jakarta.persistence.*;
import dev.mb_labs.agrume.model.user.User;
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
}