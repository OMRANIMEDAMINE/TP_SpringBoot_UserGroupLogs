package edu.polytech.tp_springboot_usergrouplogs.Repository;


import edu.polytech.tp_springboot_usergrouplogs.entities.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer> {



    //Comment implementer une methode SQL personalisé ? SELECT
    // 3 façons :

    // façon 1 : Naming Method
    List<User> findByEmail( String email);
    List<User> findByNameAndEmail(String name, String email);

    // façon 2 - JPQL based Method  :
    @Query("SELECT u FROM User u WHERE u.name = :name")
    List<User> façon1(@Param("name") String name);

    // façon 3 - Native SQL Query method:
    @Query(value = "SELECT * FROM users u WHERE u.name = :name", nativeQuery = true)
    List<User> façon2(@Param("name") String name);

    boolean existsByEmailIgnoreCase(String email);
    Optional<User> findFirstByEmailIgnoreCase(String email);

}