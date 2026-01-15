package dev.mb_labs.agrume.data.api.dto.user.request;

import dev.mb_labs.agrume.domain.model.user.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterUserRequest(@NotNull Role role,
                                  @NotBlank String nom,
                                  @NotBlank String prenom,
                                  @Email String mail,
                                  @Size(min = 6) String clearPassword) {
}