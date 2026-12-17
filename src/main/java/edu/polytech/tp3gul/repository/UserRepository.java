package edu.polytech.tp3gul.repository;


import edu.polytech.tp3gul.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
