package edu.polytech.tp_springboot_usergrouplogs.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Avec LAZY, Hibernate renvoie un "proxy" : on ignore ses champs techniques pour que le JSON fonctionne
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Schema(description = "Un utilisateur de l'application")
@Entity // This tells Hibernate to make a table out of this class
// "user" est un mot réservé en PostgreSQL : on nomme la table "users"
@Table(name = "users")
public class User {
    @Schema(description = "Identifiant généré automatiquement", example = "102",
            accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Schema(description = "Nom de l'utilisateur", example = "Amine")
    @NotBlank(message = "le nom est obligatoire")
    private String name;

    @Schema(description = "Adresse email de l'utilisateur", example = "amine@test.com")
    @NotBlank(message = "l'email est obligatoire")
    @Email(message = "l'email n'est pas valide")
    private String email;

    // Mot de passe HACHÉ avec BCrypt (jamais en clair dans la base).
    // WRITE_ONLY : on peut l'envoyer dans un JSON, mais il n'est JAMAIS renvoyé dans les réponses.
    @Schema(description = "Mot de passe (stocké haché, jamais renvoyé)", example = "secret123",
            accessMode = Schema.AccessMode.WRITE_ONLY)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    // Un user (1) a plusieurs logs (*). "mappedBy" : la clé étrangère est dans Logs.user
    // @JsonIgnore évite une boucle infinie User -> logs -> user -> logs...
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore //Pour éviter les boucles
    private List<Logs> logs = new ArrayList<>();

    // Un user (*) appartient à plusieurs groupes (*).
    // Hibernate crée la table de jointure user_groupe (user_id, groupe_id)
    @Schema(description = "Groupes auxquels appartient l'utilisateur (gérés via /groupes/{groupeId}/users/{userId})",
            accessMode = Schema.AccessMode.READ_ONLY)
    @ManyToMany(fetch = FetchType.LAZY)
    private List<Groupe> groupes = new ArrayList<>();

    public List<Logs> getLogs() {
        return logs;
    }

    public void setLogs(List<Logs> logs) {
        this.logs = logs;
    }

    public List<Groupe> getGroupes() {
        return groupes;
    }

    public void setGroupes(List<Groupe> groupes) {
        this.groupes = groupes;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id) && Objects.equals(name, user.name) && Objects.equals(email, user.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
