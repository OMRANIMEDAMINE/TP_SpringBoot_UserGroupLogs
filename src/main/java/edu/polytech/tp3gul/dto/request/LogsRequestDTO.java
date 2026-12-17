package edu.polytech.tp3gul.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;

public class LogsRequestDTO {

    @NotNull(message = "La date est obligatoire")
    @PastOrPresent(message = "La date du log ne peut pas être dans le futur.")
    private LocalDateTime date;

    @NotBlank(message = "Le contenu du log est obligatoire")
    private String content;

    @NotNull(message = "L'identifiant de l'utilisateur est obligatoire")
    private Integer userId;

    public LogsRequestDTO() {}

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}