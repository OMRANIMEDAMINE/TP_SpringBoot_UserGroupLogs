package edu.polytech.tp3gul.repository;

import edu.polytech.tp3gul.entity.Logs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogsRepository extends JpaRepository<Logs, Integer> {
}
