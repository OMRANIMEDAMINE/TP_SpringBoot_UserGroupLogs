package edu.polytech.tp_springboot_usergrouplogs.Repository;

import edu.polytech.tp_springboot_usergrouplogs.entities.Logs;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface LogsRepository extends CrudRepository<Logs, Integer> {

    // Naming Method : tous les logs d'un user (Logs.user.id)
    List<Logs> findByUserId(Integer userId);
}
