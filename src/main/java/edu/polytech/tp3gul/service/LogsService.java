
package edu.polytech.tp3gul.service;

import edu.polytech.tp3gul.dto.request.LogsRequestDTO;
import edu.polytech.tp3gul.dto.response.LogsResponseDTO;
import edu.polytech.tp3gul.entity.Logs;
import edu.polytech.tp3gul.entity.User;
import edu.polytech.tp3gul.exception.ResourceNotFoundException;
import edu.polytech.tp3gul.mapper.LogsMapper;
import edu.polytech.tp3gul.repository.LogsRepository;
import edu.polytech.tp3gul.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LogsService {

    private final LogsRepository logsRepository;
    private final UserRepository userRepository;

    public LogsService(LogsRepository logsRepository,
                       UserRepository userRepository) {
        this.logsRepository = logsRepository;
        this.userRepository = userRepository;
    }

    // Récupérer tous les logs
    public List<LogsResponseDTO> getAllLogs() {
        return logsRepository.findAll()
                .stream()
                .map(LogsMapper::toDTO)
                .toList();
    }

    // Récupérer un log par ID
    public LogsResponseDTO getLogById(Integer id) {
        Logs log = logsRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Log introuvable"));

        return LogsMapper.toDTO(log);
    }

    // Ajouter un log
    public LogsResponseDTO createLog(LogsRequestDTO dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Utilisateur introuvable"));

        Logs log = LogsMapper.toEntity(dto, user);

        Logs savedLog = logsRepository.save(log);

        return LogsMapper.toDTO(savedLog);
    }

    // Modifier un log
    public LogsResponseDTO updateLog(Integer id, LogsRequestDTO dto) {

        Logs log = logsRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Log introuvable"));

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Utilisateur introuvable"));

        log.setDate(dto.getDate());
        log.setContent(dto.getContent());
        log.setUser(user);

        Logs updatedLog = logsRepository.save(log);

        return LogsMapper.toDTO(updatedLog);
    }

    // Supprimer un log
    public void deleteLog(Integer id) {
        Logs log = logsRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Log introuvable"));

        logsRepository.delete(log);
    }
}
