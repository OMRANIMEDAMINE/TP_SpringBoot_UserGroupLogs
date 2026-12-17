package edu.polytech.tp3gul.dto.response;

public class GroupeResponseDTO {

    private Integer id;
    private String libelle;
    private Integer capacite;

    public GroupeResponseDTO() {
    }

    public GroupeResponseDTO(Integer id, String libelle,
                             Integer capacite) {
        this.id = id;
        this.libelle = libelle;
        this.capacite = capacite;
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
}