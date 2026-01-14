package dev.mb_labs.agrume.model.academic;

import dev.mb_labs.agrume.model.user.Professor;
import jakarta.persistence.OneToMany;

import java.util.Set;
import java.util.TreeSet;

public class Course {
    private String codeUE;
    private String nom;

    @OneToMany
    private Set<Professor> professors = new TreeSet<Professor>();
}
