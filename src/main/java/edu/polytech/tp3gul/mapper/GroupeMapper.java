package edu.polytech.tp3gul.mapper;

import edu.polytech.tp3gul.entity.Groupe;
import edu.polytech.tp3gul.dto.request.GroupeRequestDTO;
import edu.polytech.tp3gul.dto.response.GroupeResponseDTO;

public class GroupeMapper {

    // Convertir Groupe Entity vers GroupeResponseDTO
    public static GroupeResponseDTO toDTO(Groupe groupe) {

        if (groupe == null) {
            return null;
        }

        return new GroupeResponseDTO(
                groupe.getId(),
                groupe.getLibelle(),
                groupe.getCapacite()
        );
    }

    // Convertir GroupeRequestDTO vers Groupe Entity
    public static Groupe toEntity(GroupeRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        Groupe groupe = new Groupe();

        groupe.setLibelle(dto.getLibelle());
        groupe.setCapacite(dto.getCapacite());

        return groupe;
    }
}