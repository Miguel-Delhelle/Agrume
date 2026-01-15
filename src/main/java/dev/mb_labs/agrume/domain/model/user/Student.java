package dev.mb_labs.agrume.domain.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Student")
public class Student extends User {

    public Student() {
        super(Role.Student);
    }

    public Student(String firstName, String lastName) {
        super(firstName, lastName, Role.Student);
    }

    public Student(String firstName, String lastName, String email, String hashedPassword) {
        super(firstName, lastName, Role.Student, email, hashedPassword);
    }
}
