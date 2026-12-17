package edu.polytech.tp_springboot_usergrouplogs.Controllers;

import edu.polytech.tp_springboot_usergrouplogs.Repository.LogsRepository;
import edu.polytech.tp_springboot_usergrouplogs.Repository.UserRepository;
import edu.polytech.tp_springboot_usergrouplogs.entities.Logs;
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

@Tag(name = "Logs", description = "Journal des actions des utilisateurs")
@RestController
@RequestMapping("/logs")
public class LogsController {

    private final LogsRepository logsRepository;
    private final UserRepository userRepository;

    public LogsController(LogsRepository logsRepository, UserRepository userRepository) {
        this.logsRepository = logsRepository;
        this.userRepository = userRepository;
    }

    // POST /logs/add/1   Body JSON : { "content": "Connexion" }
    // Ajoute un log au user n°1, avec la date du moment
    @Operation(summary = "Ajouter un log à un utilisateur",
            description = "La date est remplie automatiquement avec la date du moment. Seul \"content\" est à envoyer.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Log créé, renvoie le log avec son id et sa date"),
            @ApiResponse(responseCode = "404", description = "Utilisateur introuvable", content = @Content)
    })
    @PostMapping("/{userId}")
    public Logs addLog(@Parameter(description = "Id de l'utilisateur concerné", example = "102")
                       @PathVariable Integer userId, @Valid @RequestBody Logs log) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + userId + " introuvable"));
        log.setUser(user);
        log.setDate(new java.util.Date());
        return logsRepository.save(log);
    }

    // GET /logs/all
    @Operation(summary = "Lister tous les logs")
    @ApiResponse(responseCode = "200", description = "Liste des logs avec leur utilisateur")
    @GetMapping("/")
    public Iterable<Logs> getAllLogs() {
        return logsRepository.findAll();
    }

    // GET /logs/user/1 : les logs du user n°1
    @Operation(summary = "Lister les logs d'un utilisateur")
    @ApiResponse(responseCode = "200", description = "Logs de l'utilisateur (liste vide si aucun)")
    @GetMapping("/user/{userId}")
    public List<Logs> getLogsOfUser(@Parameter(description = "Id de l'utilisateur", example = "102")
                                    @PathVariable Integer userId) {
        return logsRepository.findByUserId(userId);
    }

    // GET /logs/1 : un seul log
    @Operation(summary = "Récupérer un log par son id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Log trouvé"),
            @ApiResponse(responseCode = "404", description = "Log introuvable", content = @Content)
    })
    @GetMapping("/{id}")
    public Logs getLog(@Parameter(description = "Id du log", example = "5")
                       @PathVariable Integer id) {
        return logsRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Log " + id + " introuvable"));
    }

    // PUT /logs/update/1   Body JSON : { "content": "Connexion réussie" }
    @Operation(summary = "Modifier le contenu d'un log", description = "Seul le champ \"content\" est modifié.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Log modifié"),
            @ApiResponse(responseCode = "404", description = "Log introuvable", content = @Content)
    })
    @PutMapping("/{id}")
    public Logs updateLog(@Parameter(description = "Id du log à modifier", example = "5")
                          @PathVariable Integer id, @Valid @RequestBody Logs newLog) {
        Logs log = getLog(id);
        log.setContent(newLog.getContent());
        return logsRepository.save(log);
    }

    // DELETE /logs/delete/1
    @Operation(summary = "Supprimer un log")
    @ApiResponse(responseCode = "200", description = "Log supprimé")
    @DeleteMapping("/{id}")
    public void deleteLog(@Parameter(description = "Id du log à supprimer", example = "5")
                          @PathVariable Integer id) {
        logsRepository.deleteById(id);
    }
}
