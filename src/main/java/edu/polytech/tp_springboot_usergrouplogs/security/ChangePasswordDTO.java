package edu.polytech.tp_springboot_usergrouplogs.security;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Changement de mot de passe")
public class ChangePasswordDTO {

    @Schema(description = "Mot de passe actuel", example = "secret123")
    @NotBlank(message = "le mot de passe actuel est obligatoire")
    private String currentPassword;

    @Schema(description = "Nouveau mot de passe (6 caractères minimum)", example = "nouveau123")
    @NotBlank(message = "le nouveau mot de passe est obligatoire")
    @Size(min = 6, message = "le nouveau mot de passe doit contenir au moins 6 caractères")
    private String newPassword;

    public ChangePasswordDTO() {
    }

    public String getCurrentPassword() { return currentPassword; }
    public void setCurrentPassword(String currentPassword) { this.currentPassword = currentPassword; }
    public String getNewPassword() { return newPassword; }
    public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
}
