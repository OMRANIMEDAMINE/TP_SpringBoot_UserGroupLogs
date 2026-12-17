
package edu.polytech.tp3gul.service;

import edu.polytech.tp3gul.dto.request.UserRequestDTO;
import edu.polytech.tp3gul.dto.response.UserResponseDTO;
import edu.polytech.tp3gul.entity.User;
import edu.polytech.tp3gul.entity.Groupe;
import edu.polytech.tp3gul.exception.ResourceNotFoundException;
import edu.polytech.tp3gul.mapper.UserMapper;
import edu.polytech.tp3gul.repository.UserRepository;
import edu.polytech.tp3gul.repository.GroupeRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final GroupeRepository groupeRepository;

    public UserService(UserRepository userRepository,
                       GroupeRepository groupeRepository) {
        this.userRepository = userRepository;
        this.groupeRepository = groupeRepository;
    }

    // Récupérer tous les utilisateurs
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .toList();
    }

    // Récupérer un utilisateur par ID
    public UserResponseDTO getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Utilisateur introuvable"));

        return UserMapper.toDTO(user);
    }

    // Ajouter un utilisateur
    public UserResponseDTO createUser(UserRequestDTO dto) {
        User user = UserMapper.toEntity(dto);
        User savedUser = userRepository.save(user);

        return UserMapper.toDTO(savedUser);
    }

    // Modifier un utilisateur
    public UserResponseDTO updateUser(Integer id, UserRequestDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Utilisateur introuvable"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        User updatedUser = userRepository.save(user);

        return UserMapper.toDTO(updatedUser);
    }

    // Supprimer un utilisateur
    public void deleteUser(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Utilisateur introuvable"));

        userRepository.delete(user);
    }

    // Ajouter un utilisateur à un groupe
    public UserResponseDTO addUserToGroup(Integer userId, Integer groupeId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Utilisateur introuvable"));

        Groupe groupe = groupeRepository.findById(groupeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Groupe introuvable"));

        if (user.getGroupes() == null) {
            user.setGroupes(new java.util.ArrayList<>());
        }

        if (!user.getGroupes().contains(groupe)) {
            user.getGroupes().add(groupe);
        }

        User updatedUser = userRepository.save(user);

        return UserMapper.toDTO(updatedUser);
    }
}
