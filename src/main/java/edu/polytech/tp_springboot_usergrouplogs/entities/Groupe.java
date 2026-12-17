package edu.polytech.tp_springboot_usergrouplogs.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Schema(description = "Un groupe d'utilisateurs avec une capacité maximale")
@Entity
public class Groupe {
    @Schema(description = "Identifiant généré automatiquement", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(description = "Nom du groupe", example = "GL5")
    @NotBlank(message = "le libellé est obligatoire")
    private String libelle;

    @Schema(description = "Nombre maximum de membres", example = "30")
    @NotNull(message = "la capacité est obligatoire")
    @Min(value = 1, message = "la capacité doit être au moins 1")
    private Integer capacite;

    @Schema(description = "Description du groupe (optionnelle)", example = "Groupe du soir")
    private String description;

    // Côté "inverse" de la relation *-* : c'est User qui gère la table de jointure.
    // @JsonIgnore évite une boucle infinie User -> groupes -> users -> groupes...
    @ManyToMany(mappedBy = "groupes", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<User> users = new ArrayList<>();

    public Groupe() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getCapacite() {
        return capacite;
    }

    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
}
