package dev.mb_labs.agrume.model.user;


import dev.mb_labs.agrume.model.academic.Course;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "user_")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @OneToMany(mappedBy = "professor")
    private Set<Course> coursesTaught;

    public User() {}

    //getters and setters...
}