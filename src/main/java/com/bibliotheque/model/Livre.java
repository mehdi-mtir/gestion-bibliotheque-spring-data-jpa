package com.bibliotheque.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name = "livre")
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false, unique = true)
    private String isbn;

    private Integer anneePublication;
    private Integer nombrePages;

    // Relation Many-To-One avec Auteur
    // @JsonBackReference côté enfant pour gérer la sérialisation bidirectionnelle
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteur_id", nullable = false)
    @NotNull(message = "L'auteur est obligatoire")
    @JsonBackReference
    private Auteur auteur;

    public Livre() {}

    public Livre(String titre, String isbn, Integer anneePublication,
                 Integer nombrePages, Auteur auteur) {
        this.titre = titre;
        this.isbn = isbn;
        this.anneePublication = anneePublication;
        this.nombrePages = nombrePages;
        this.auteur = auteur;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getAnneePublication() { return anneePublication; }
    public void setAnneePublication(Integer anneePublication) { this.anneePublication = anneePublication; }
    public Integer getNombrePages() { return nombrePages; }
    public void setNombrePages(Integer nombrePages) { this.nombrePages = nombrePages; }
    public Auteur getAuteur() { return auteur; }
    public void setAuteur(Auteur auteur) { this.auteur = auteur; }
}