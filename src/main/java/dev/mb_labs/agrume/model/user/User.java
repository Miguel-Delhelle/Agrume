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

    private String email;

    @Column(name = "hashed_password", nullable = false)
    private String hashedPassword;


    @OneToMany(mappedBy = "professor")
    private Set<Course> coursesTaught;

    public User() {}

    public User(Role role) {
        this.setRole(role);
    }

    public User(String firstName, String lastName, Role role) {
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setRole(role);
    }

    public User(String firstName, String lastName, Role role, String email, String hashedPassword) {
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setRole(role);
        this.setEmail(email);
        this.setHashedPassword(hashedPassword);
    }


    //getters and setters...

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Set<Course> getCoursesTaught() {
        return coursesTaught;
    }

    public void setCoursesTaught(Set<Course> coursesTaught) {
        this.coursesTaught = coursesTaught;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }
}