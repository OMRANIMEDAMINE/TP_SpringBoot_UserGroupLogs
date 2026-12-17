package edu.polytech.tp_springboot_usergrouplogs.security;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// DTO = Data Transfer Object : un objet simple qui ne contient QUE les champs
// envoyés par le client pour cette requête (pas d'id, pas de relations JPA).
@Schema(description = "Identifiants envoyés pour se connecter")
public class UserAuthDTO {

    @Schema(description = "Email de l'utilisateur", example = "amine@test.com")
    @NotBlank(message = "l'email est obligatoire")
    @Email(message = "l'email n'est pas valide")
    private String email;

    @Schema(description = "Mot de passe", example = "secret123")
    @NotBlank(message = "le mot de passe est obligatoire")
    private String password;

    public UserAuthDTO() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
