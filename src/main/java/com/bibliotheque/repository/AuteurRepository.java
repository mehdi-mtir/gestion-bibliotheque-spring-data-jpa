package com.bibliotheque.repository;

import com.bibliotheque.model.Auteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuteurRepository extends JpaRepository<Auteur, Long> {

    // Trouver les auteurs par nationalité (utilisé dans AuteurController)
    List<Auteur> findByNationalite(String nationalite);

    // Recherche d'auteurs par mot-clé (nom ou prénom) - utilisé dans AuteurController et BibliothequeService
    @Query("SELECT a FROM Auteur a WHERE " +
            "LOWER(a.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(a.prenom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(a.nationalite) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Auteur> searchByKeyword(@Param("keyword") String keyword);

}