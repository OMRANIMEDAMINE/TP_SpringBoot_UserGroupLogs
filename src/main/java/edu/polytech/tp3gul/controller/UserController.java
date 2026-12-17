
package edu.polytech.tp3gul.controller;

import edu.polytech.tp3gul.dto.request.UserRequestDTO;
import edu.polytech.tp3gul.dto.response.UserResponseDTO;
import edu.polytech.tp3gul.response.ApiResponse;
import edu.polytech.tp3gul.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET : récupérer tous les utilisateurs
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponseDTO>>> getAllUsers() {

        List<UserResponseDTO> users = userService.getAllUsers();

        return ResponseEntity.ok(
                ApiResponse.success("Users retrieved successfully", users)
        );
    }

    // GET : récupérer un utilisateur par ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUserById(
            @PathVariable Integer id) {

        UserResponseDTO user = userService.getUserById(id);

        return ResponseEntity.ok(
                ApiResponse.success("User retrieved successfully", user)
        );
    }

    // POST : ajouter un utilisateur
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDTO>> createUser(
            @Valid @RequestBody UserRequestDTO dto) {

        UserResponseDTO user = userService.createUser(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", user));
    }

    // PUT : modifier un utilisateur
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> updateUser(
            @PathVariable Integer id,
            @Valid @RequestBody UserRequestDTO dto) {

        UserResponseDTO user = userService.updateUser(id, dto);

        return ResponseEntity.ok(
                ApiResponse.success("User updated successfully", user)
        );
    }

    // DELETE : supprimer un utilisateur
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(
            @PathVariable Integer id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>success("User deleted successfully", null)
        );
    }

    // POST : ajouter un utilisateur à un groupe
    @PostMapping("/{userId}/groupes/{groupeId}")
    public ResponseEntity<ApiResponse<UserResponseDTO>> addUserToGroup(
            @PathVariable Integer userId,
            @PathVariable Integer groupeId) {

        UserResponseDTO user = userService.addUserToGroup(userId, groupeId);

        return ResponseEntity.ok(
                ApiResponse.success("User added to group successfully", user)
        );
    }
}
