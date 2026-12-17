package edu.polytech.tp_springboot_usergrouplogs.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.Date;

@Schema(description = "Une action enregistrée pour un utilisateur")
@Entity
public class Logs {
    @Schema(description = "Identifiant généré automatiquement", example = "5",
            accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(description = "Date de création du log, remplie automatiquement par le serveur",
            example = "2026-12-06T13:02:03Z", accessMode = Schema.AccessMode.READ_ONLY)
    private Date date;

    @Schema(description = "Description de l'action", example = "Connexion")
    @NotBlank(message = "le contenu est obligatoire")
    private String content;

    // Plusieurs logs (*) appartiennent à un seul user (1)
    // => la table logs contient une clé étrangère user_id
    // EAGER : un log n'a de sens qu'avec son user, et c'est UN SEUL objet (pas une liste),
    // donc le charger tout de suite (jointure SQL) coûte peu.
    // À l'inverse, les listes (User.logs, User.groupes, Groupe.users) restent en LAZY :
    // elles peuvent contenir des milliers d'éléments qu'on n'utilise pas toujours.
    @Schema(description = "Utilisateur concerné (défini par l'URL, pas par le body)",
            accessMode = Schema.AccessMode.READ_ONLY)
    @ManyToOne(fetch = FetchType.EAGER)
    private User user;

    public Logs() {
    }

    public Logs(String content, User user) {
        this.date = new Date();
        this.content = content;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
