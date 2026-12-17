
package edu.polytech.tp3gul.service;

import edu.polytech.tp3gul.dto.request.GroupeRequestDTO;
import edu.polytech.tp3gul.dto.response.GroupeResponseDTO;
import edu.polytech.tp3gul.entity.Groupe;
import edu.polytech.tp3gul.exception.ResourceNotFoundException;
import edu.polytech.tp3gul.mapper.GroupeMapper;
import edu.polytech.tp3gul.repository.GroupeRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GroupeService {

    private final GroupeRepository groupeRepository;

    public GroupeService(GroupeRepository groupeRepository) {
        this.groupeRepository = groupeRepository;
    }

    // Récupérer tous les groupes
    public List<GroupeResponseDTO> getAllGroupes() {
        return groupeRepository.findAll()
                .stream()
                .map(GroupeMapper::toDTO)
                .toList();
    }

    // Récupérer un groupe par ID
    public GroupeResponseDTO getGroupeById(Integer id) {
        Groupe groupe = groupeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Groupe introuvable"));

        return GroupeMapper.toDTO(groupe);
    }

    // Ajouter un groupe
    public GroupeResponseDTO createGroupe(GroupeRequestDTO dto) {
        Groupe groupe = GroupeMapper.toEntity(dto);
        Groupe savedGroupe = groupeRepository.save(groupe);

        return GroupeMapper.toDTO(savedGroupe);
    }

    // Modifier un groupe
    public GroupeResponseDTO updateGroupe(Integer id, GroupeRequestDTO dto) {
        Groupe groupe = groupeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Groupe introuvable"));

        groupe.setLibelle(dto.getLibelle());
        groupe.setCapacite(dto.getCapacite());

        Groupe updatedGroupe = groupeRepository.save(groupe);

        return GroupeMapper.toDTO(updatedGroupe);
    }

    // Supprimer un groupe
    public void deleteGroupe(Integer id) {
        Groupe groupe = groupeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Groupe introuvable"));

        groupeRepository.delete(groupe);
    }
}
