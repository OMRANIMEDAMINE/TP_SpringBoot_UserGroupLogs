package edu.polytech.tp_springboot_usergrouplogs.Repository;

import edu.polytech.tp_springboot_usergrouplogs.entities.Groupe;
import org.springframework.data.repository.CrudRepository;

public interface GroupeRepository extends CrudRepository<Groupe, Integer> {

    // Naming Methods : Spring génère la requête SQL à partir du nom de la méthode.
    // Existe-t-il déjà un groupe avec ce libellé ? (sans tenir compte des majuscules : "gl4" = "GL4")
    boolean existsByLibelleIgnoreCase(String libelle);

    // Même question, mais en ignorant le groupe n°id (utile quand on modifie ce groupe lui-même)
    boolean existsByLibelleIgnoreCaseAndIdNot(String libelle, Integer id);
}
