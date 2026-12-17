package edu.polytech.tp_springboot_usergrouplogs.Controllers;

import edu.polytech.tp_springboot_usergrouplogs.Repository.GroupeRepository;
import edu.polytech.tp_springboot_usergrouplogs.Repository.UserRepository;
import edu.polytech.tp_springboot_usergrouplogs.entities.Groupe;
import edu.polytech.tp_springboot_usergrouplogs.entities.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Groupes", description = "Gestion des groupes et de leurs membres")
@RestController
@RequestMapping("/groupes")
public class GroupeController {

    private final GroupeRepository groupeRepository;
    private final UserRepository userRepository;

    public GroupeController(GroupeRepository groupeRepository, UserRepository userRepository) {
        this.groupeRepository = groupeRepository;
        this.userRepository = userRepository;
    }

    // POST /groupes/add   Body JSON : { "libelle": "GL5", "capacite": 30 }
    @Operation(summary = "Créer un groupe", description = "Le libellé doit être unique (sans tenir compte des majuscules).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Groupe créé, renvoie le groupe avec son id"),
            @ApiResponse(responseCode = "409", description = "Un groupe avec ce libellé existe déjà", content = @Content)
    })
    @PostMapping("/")
    public Groupe addGroupe(@Valid @RequestBody Groupe groupe) {
        groupe.setLibelle(groupe.getLibelle().trim());
        if (groupeRepository.existsByLibelleIgnoreCase(groupe.getLibelle())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un groupe nommé « " + groupe.getLibelle() + " » existe déjà");
        }
        return groupeRepository.save(groupe);
    }

    // GET /groupes/all
    @Operation(summary = "Lister tous les groupes")
    @ApiResponse(responseCode = "200", description = "Liste des groupes")
    @GetMapping("/")
    public Iterable<Groupe> getAllGroupes() {
        return groupeRepository.findAll();
    }

    // GET /groupes/1 : un seul groupe
    @Operation(summary = "Récupérer un groupe par son id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Groupe trouvé"),
            @ApiResponse(responseCode = "404", description = "Groupe introuvable", content = @Content)
    })
    @GetMapping("/{id}")
    public Groupe getGroupe(@Parameter(description = "Id du groupe", example = "1")
                            @PathVariable Integer id) {
        return groupeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Groupe " + id + " introuvable"));
    }

    // PUT /groupes/update/1   Body JSON : { "libelle": "GL5 soir", "capacite": 35 }
    @Operation(summary = "Modifier un groupe", description = "Met à jour le libellé et la capacité du groupe.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Groupe modifié"),
            @ApiResponse(responseCode = "404", description = "Groupe introuvable", content = @Content),
            @ApiResponse(responseCode = "409", description = "Un autre groupe porte déjà ce libellé", content = @Content)
    })
    @PutMapping("/{id}")
    public Groupe updateGroupe(@Parameter(description = "Id du groupe à modifier", example = "1")
                               @PathVariable Integer id, @Valid @RequestBody Groupe newGroupe) {
        Groupe groupe = getGroupe(id);
        String libelle = newGroupe.getLibelle().trim();
        // on autorise à garder son propre nom, mais pas à prendre celui d'un AUTRE groupe
        if (groupeRepository.existsByLibelleIgnoreCaseAndIdNot(libelle, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un groupe nommé « " + libelle + " » existe déjà");
        }
        groupe.setLibelle(libelle);
        groupe.setCapacite(newGroupe.getCapacite());
        groupe.setDescription(newGroupe.getDescription());
        return groupeRepository.save(groupe);
    }

    // DELETE /groupes/1/users/2 : retire le user n°2 du groupe n°1
    @Operation(summary = "Retirer un utilisateur d'un groupe")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur retiré, renvoie l'utilisateur mis à jour"),
            @ApiResponse(responseCode = "404", description = "Groupe ou utilisateur introuvable", content = @Content)
    })
    @DeleteMapping("/{groupeId}/users/{userId}")
    public User removeUserFromGroupe(@Parameter(description = "Id du groupe", example = "3") @PathVariable Integer groupeId,
                                     @Parameter(description = "Id de l'utilisateur", example = "104") @PathVariable Integer userId) {
        Groupe groupe = getGroupe(groupeId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + userId + " introuvable"));
        user.getGroupes().remove(groupe);
        return userRepository.save(user);
    }

    // POST /groupes/1/users/2 : met le user n°2 dans le groupe n°1
    @Operation(summary = "Ajouter un utilisateur à un groupe",
            description = "Refusé si le groupe a atteint sa capacité. Sans effet si l'utilisateur est déjà membre.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateur ajouté, renvoie l'utilisateur avec ses groupes"),
            @ApiResponse(responseCode = "400", description = "Groupe plein", content = @Content),
            @ApiResponse(responseCode = "404", description = "Groupe ou utilisateur introuvable", content = @Content)
    })
    @PostMapping("/{groupeId}/users/{userId}")
    public User addUserToGroupe(@Parameter(description = "Id du groupe", example = "1") @PathVariable Integer groupeId,
                                @Parameter(description = "Id de l'utilisateur", example = "2") @PathVariable Integer userId) {
        Groupe groupe = groupeRepository.findById(groupeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Groupe " + groupeId + " introuvable"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + userId + " introuvable"));

        if (groupe.getCapacite() != null && groupe.getUsers().size() >= groupe.getCapacite()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Groupe plein");
        }
        if (!user.getGroupes().contains(groupe)) {
            // User est le côté "propriétaire" de la relation : c'est lui qu'on modifie
            user.getGroupes().add(groupe);
            userRepository.save(user);
        }
        return user;
    }

    // GET /groupes/1/users : les users du groupe n°1
    @Operation(summary = "Lister les membres d'un groupe")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Utilisateurs du groupe"),
            @ApiResponse(responseCode = "404", description = "Groupe introuvable", content = @Content)
    })
    @GetMapping("/{groupeId}/users")
    public List<User> getUsersOfGroupe(@Parameter(description = "Id du groupe", example = "1")
                                       @PathVariable Integer groupeId) {
        Groupe groupe = groupeRepository.findById(groupeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Groupe " + groupeId + " introuvable"));
        return groupe.getUsers();
    }

    // DELETE /groupes/delete/1
    @Operation(summary = "Supprimer un groupe",
            description = "Retire d'abord le groupe de tous ses membres, puis le supprime. Sans effet si l'id n'existe pas.")
    @ApiResponse(responseCode = "200", description = "Groupe supprimé (ou inexistant)")
    @DeleteMapping("/{id}")
    public void deleteGroupe(@Parameter(description = "Id du groupe à supprimer", example = "3")
                             @PathVariable Integer id) {
        Groupe groupe = groupeRepository.findById(id).orElse(null);
        if (groupe == null) return;
        // on retire d'abord le groupe de chaque user (sinon la table user_groupe bloque la suppression)
        for (User user : groupe.getUsers()) {
            user.getGroupes().remove(groupe);
            userRepository.save(user);
        }
        groupeRepository.delete(groupe);
    }
}
