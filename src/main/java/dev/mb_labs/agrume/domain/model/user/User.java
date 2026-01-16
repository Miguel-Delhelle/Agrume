package dev.mb_labs.agrume.domain.model.user;


import dev.mb_labs.agrume.domain.model.academic.Course;
import jakarta.persistence.*;
import org.hibernate.validator.constraints.UniqueElements;

import java.util.Objects;
import java.util.Set;


/*
 * NOTE: SINGLE TABLE INHERITANCE LIMITATION
 *
 * This entity uses the "Single Table" inheritance strategy. This means the
 * 'role' column acts as a discriminator that determines the Java class type
 * (Student, Professor, etc.) at the moment of instantiation.
 *
 * * Possible limitation of this or issue with this (we will have request see):
 * You cannot change a User's role simply by updating a field (e.g.,
 * user.setRole(Role.Manager)). Because the Java object type (e.g., instance
 * of 'Student') is fixed at creation, 'casting' an entity request a different
 * subclass at runtime is impossible.
 * * To change a user role, you must delete the existing entity (e.g., delete the 'Student' record) and
 * create a new entity of the target type (e.g., create a new 'Manager') with
 * the same data.
 *
 * * How request refactor if this becomes a blocker:
 * 1. Remove @Inheritance, @DiscriminatorColumn, and @DiscriminatorValue annotations.
 * 2. Delete the subclasses (Student, Professor, etc.).
 * 3. In User.java, change the 'role' field annotation request standard read/write:
 * @Column(nullable = false) (remove insertable=false, updatable=false).
 * 4. Handle logic checks (e.g., if (user.getRole() == Role.STUDENT)) manually
 * instead of relying on polymorphism.
 * -----------------------------------------------------------------------------
 */

@Entity
@Table(name = "user_")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "role",
        discriminatorType = DiscriminatorType.STRING
)
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, insertable = false, updatable = false)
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

    //only for Java state, it won't affect the DB directly (the class type does)
    //ideally, setRole should be protected or removed if the class type dictates the role,
    //but keeping it is fine for the constructor logic.
    public void setRole(Role role) {
        this.role = role;
    }

    public Set<Course> getCourses() {
        return coursesTaught;
    }

    public void setCourses(Set<Course> coursesTaught) {
        this.coursesTaught = coursesTaught;
    }

    public String getEMail() {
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id && Objects.equals(firstName, user.firstName) && Objects.equals(lastName, user.lastName) && role == user.role && Objects.equals(email, user.email) && Objects.equals(hashedPassword, user.hashedPassword) && Objects.equals(coursesTaught, user.coursesTaught);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, role, email);
    }
}