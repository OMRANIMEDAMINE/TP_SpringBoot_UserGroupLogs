package edu.polytech.tp3gul.dto.response;

import java.time.LocalDateTime;

public class LogsResponseDTO {

    private Integer id;
    private LocalDateTime date;
    private String content;
    private Integer userId;

    public LogsResponseDTO() {
    }

    public LogsResponseDTO(Integer id, LocalDateTime date,
                           String content, Integer userId) {
        this.id = id;
        this.date = date;
        this.content = content;
        this.userId = userId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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