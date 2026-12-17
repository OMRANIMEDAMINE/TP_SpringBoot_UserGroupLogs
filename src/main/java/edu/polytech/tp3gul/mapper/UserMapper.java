package edu.polytech.tp3gul.mapper;

import edu.polytech.tp3gul.entity.User;
import edu.polytech.tp3gul.dto.request.UserRequestDTO;
import edu.polytech.tp3gul.dto.response.UserResponseDTO;

public class UserMapper {

    // Convertir User Entity vers UserResponseDTO
    public static UserResponseDTO toDTO(User user) {

        if (user == null) {
            return null;
        }

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    // Convertir UserRequestDTO vers User Entity
    public static User toEntity(UserRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        return user;
    }
}