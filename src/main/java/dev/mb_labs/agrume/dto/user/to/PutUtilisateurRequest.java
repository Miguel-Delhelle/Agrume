package dev.mb_labs.agrume.dto.user.to;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PutUtilisateurRequest(@NotBlank String nom,
                                    @NotBlank String prenom,
                                    @Email String mail,
                                    @Size(min = 6) String clearPassword) {
}
