package com.bibliotheque.repository;

import com.bibliotheque.model.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface LivreRepository extends JpaRepository<Livre, Long> {

    // Recherche par ISBN
    Optional<Livre> findByIsbn(String isbn);

    // Recherche par auteur
    List<Livre> findByAuteurId(Long auteurId);

    // Recherche par titre (partiel, insensible à la casse)
    @Query("SELECT l FROM Livre l WHERE LOWER(l.titre) LIKE LOWER(CONCAT('%', :titre, '%'))")
    List<Livre> searchByTitre(@Param("titre") String titre);

    // Livres récents
    List<Livre> findByAnneePublicationGreaterThan(int annee);

    // Requête pour joindre Auteur (utilisée dans le paramètre `withAuteur`)
    @Query("SELECT l FROM Livre l JOIN FETCH l.auteur")
    List<Livre> findAllWithAuteur();

    @Query("SELECT l FROM Livre l JOIN FETCH l.auteur WHERE l.id = :id")
    Optional<Livre> findByIdWithAuteur(@Param("id") Long id);

    // Statistiques : nombre de livres par auteur
    @Query("""
           SELECT new map(a.nom as auteurNom, COUNT(l.id) as totalLivres)
           FROM Livre l JOIN l.auteur a
           GROUP BY a.nom
           """)
    List<Map<String, Object>> countLivresParAuteur();
}