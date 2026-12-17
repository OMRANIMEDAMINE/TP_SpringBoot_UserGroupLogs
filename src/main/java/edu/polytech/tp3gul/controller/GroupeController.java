
package edu.polytech.tp3gul.controller;

import edu.polytech.tp3gul.dto.request.GroupeRequestDTO;
import edu.polytech.tp3gul.dto.response.GroupeResponseDTO;
import edu.polytech.tp3gul.response.ApiResponse;
import edu.polytech.tp3gul.service.GroupeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/groupes")
public class GroupeController {

    private final GroupeService groupeService;

    public GroupeController(GroupeService groupeService) {
        this.groupeService = groupeService;
    }

    // GET : récupérer tous les groupes
    @GetMapping
    public ResponseEntity<ApiResponse<List<GroupeResponseDTO>>> all() {

        List<GroupeResponseDTO> groupes = groupeService.getAllGroupes();

        return ResponseEntity.ok(
                ApiResponse.success("Groupes retrieved successfully", groupes)
        );
    }

    // POST : ajouter un groupe
    @PostMapping
    public ResponseEntity<ApiResponse<GroupeResponseDTO>> newGroupe(
            @Valid @RequestBody GroupeRequestDTO dto) {

        GroupeResponseDTO created = groupeService.createGroupe(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Groupe created successfully", created));
    }

    // GET : récupérer un groupe par ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GroupeResponseDTO>> one(
            @PathVariable Integer id) {

        GroupeResponseDTO groupe = groupeService.getGroupeById(id);

        return ResponseEntity.ok(
                ApiResponse.success("Groupe retrieved successfully", groupe)
        );
    }

    // DELETE : supprimer un groupe
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteGroupe(
            @PathVariable Integer id) {

        groupeService.deleteGroupe(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>success("Groupe deleted successfully", null)
        );
    }

    // PUT : modifier un groupe
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<GroupeResponseDTO>> updateGroupe(
            @PathVariable Integer id,
            @Valid @RequestBody GroupeRequestDTO dto) {

        GroupeResponseDTO updated = groupeService.updateGroupe(id, dto);

        return ResponseEntity.ok(
                ApiResponse.success("Groupe updated successfully", updated)
        );
    }
}
