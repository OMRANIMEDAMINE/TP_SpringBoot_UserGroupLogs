package edu.polytech.tp_springboot_usergrouplogs.Security;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Données envoyées pour créer un compte (inscription publique).
@Schema(description = "Inscription d'un nouvel utilisateur")
public class RegisterDTO {

    @Schema(description = "Nom de l'utilisateur", example = "Amine")
    @NotBlank(message = "le nom est obligatoire")
    private String name;

    @Schema(description = "Email de l'utilisateur", example = "amine@test.com")
    @NotBlank(message = "l'email est obligatoire")
    @Email(message = "l'email n'est pas valide")
    private String email;

    @Schema(description = "Mot de passe (6 caractères minimum)", example = "secret123")
    @NotBlank(message = "le mot de passe est obligatoire")
    @Size(min = 6, message = "le mot de passe doit contenir au moins 6 caractères")
    private String password;

    public RegisterDTO() {
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}