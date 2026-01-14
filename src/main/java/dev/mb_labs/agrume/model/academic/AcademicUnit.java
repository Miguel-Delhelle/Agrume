package dev.mb_labs.agrume.model.academic;

import dev.mb_labs.agrume.model.user.Professor;
import jakarta.persistence.OneToOne;

public class AcademicUnit {

    private String acronyme;
    private String nom;

    @OneToOne
    private Professor responsable;

}
