package edu.polytech.tp3gul.mapper;

import edu.polytech.tp3gul.entity.Logs;
import edu.polytech.tp3gul.entity.User;
import edu.polytech.tp3gul.dto.request.LogsRequestDTO;
import edu.polytech.tp3gul.dto.response.LogsResponseDTO;

public class LogsMapper {

    // Convertir Logs Entity vers LogsResponseDTO
    public static LogsResponseDTO toDTO(Logs log) {

        if (log == null) {
            return null;
        }

        Integer userId = null;

        if (log.getUser() != null) {
            userId = log.getUser().getId();
        }

        return new LogsResponseDTO(
                log.getId(),
                log.getDate(),
                log.getContent(),
                userId
        );
    }

    // Convertir LogsRequestDTO vers Logs Entity
    public static Logs toEntity(LogsRequestDTO dto, User user) {

        if (dto == null) {
            return null;
        }

        Logs log = new Logs();

        log.setDate(dto.getDate());
        log.setContent(dto.getContent());
        log.setUser(user);

        return log;
    }
}