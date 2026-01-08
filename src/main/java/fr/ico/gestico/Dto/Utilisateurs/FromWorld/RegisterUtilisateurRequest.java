package fr.ico.gestico.Dto.Utilisateurs.FromWorld;

import fr.ico.gestico.Models.Utilisateurs.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterUtilisateurRequest(@NotNull Role role,
                                         @NotBlank String nom,
                                         @NotBlank String prenom,
                                         @Email String mail,
                                         @Size(min = 6) String clearPassword) {
}