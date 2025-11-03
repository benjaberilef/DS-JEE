package com.illef.ecoleproject.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Enseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères.")
    private String nom;

    @NotBlank(message = "La spécialité est obligatoire.")
    @Size(min = 2, max = 100, message = "La spécialité doit contenir entre 2 et 100 caractères.")
    private String specialite;

    @OneToMany(mappedBy = "enseignant", cascade = CascadeType.ALL)
    private List<Cours> cours = new ArrayList<>();

    public Enseignant() {}

    public Enseignant(String nom, String specialite) {
        this.nom = nom;
        this.specialite = specialite;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public List<Cours> getCours() { return cours; }
    public void setCours(List<Cours> cours) { this.cours = cours; }
}
