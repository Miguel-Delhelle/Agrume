package dev.mb_labs.agrume.model.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ETUDIANT")
public class Student extends User {

    private Student(){
        super();
    }

    public Student(String nom, String prenom, String mail, String hashedPassword) {
        super(Role.STUDENT,nom, prenom, mail,hashedPassword);
    }
}
