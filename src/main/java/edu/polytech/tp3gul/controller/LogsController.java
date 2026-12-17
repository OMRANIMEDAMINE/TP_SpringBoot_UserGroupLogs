
package edu.polytech.tp3gul.controller;

import edu.polytech.tp3gul.dto.request.LogsRequestDTO;
import edu.polytech.tp3gul.dto.response.LogsResponseDTO;
import edu.polytech.tp3gul.response.ApiResponse;
import edu.polytech.tp3gul.service.LogsService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/logs")
public class LogsController {

    private final LogsService logsService;

    public LogsController(LogsService logsService) {
        this.logsService = logsService;
    }

    // GET : récupérer tous les logs
    @GetMapping
    public ResponseEntity<ApiResponse<List<LogsResponseDTO>>> all() {

        List<LogsResponseDTO> logs = logsService.getAllLogs();

        return ResponseEntity.ok(
                ApiResponse.success("Logs retrieved successfully", logs)
        );
    }

    // POST : ajouter un log
    @PostMapping
    public ResponseEntity<ApiResponse<LogsResponseDTO>> newLog(
            @Valid @RequestBody LogsRequestDTO dto) {

        LogsResponseDTO created = logsService.createLog(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Log created successfully", created));
    }

    // GET : récupérer un log par ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LogsResponseDTO>> one(
            @PathVariable Integer id) {

        LogsResponseDTO log = logsService.getLogById(id);

        return ResponseEntity.ok(
                ApiResponse.success("Log retrieved successfully", log)
        );
    }

    // DELETE : supprimer un log
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteLog(
            @PathVariable Integer id) {

        logsService.deleteLog(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>success("Log deleted successfully", null)
        );
    }

    // PUT : modifier un log
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LogsResponseDTO>> updateLog(
            @PathVariable Integer id,
            @Valid @RequestBody LogsRequestDTO dto) {

        LogsResponseDTO updated = logsService.updateLog(id, dto);

        return ResponseEntity.ok(
                ApiResponse.success("Log updated successfully", updated)
        );
    }
}
