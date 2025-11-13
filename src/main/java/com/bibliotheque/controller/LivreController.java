package com.bibliotheque.controller;

import com.bibliotheque.exception.ResourceNotFoundException;
import com.bibliotheque.model.Livre;
import com.bibliotheque.repository.LivreRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/livres")
@CrossOrigin(origins = "*")
public class LivreController {

    private static final Logger logger = LoggerFactory.getLogger(LivreController.class);

    private final LivreRepository livreRepository;

    public LivreController(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    @GetMapping
    public ResponseEntity<List<Livre>> getAllLivres(
            @RequestParam(required = false, defaultValue = "false") boolean withAuteur) {
        logger.info("GET /api/livres?withAuteur={} - Récupération de tous les livres", withAuteur);

        List<Livre> livres = withAuteur ?
                livreRepository.findAllWithAuteur() :
                livreRepository.findAll();

        return ResponseEntity.ok(livres);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "false") boolean withAuteur) {
        logger.info("GET /api/livres/{}?withAuteur={} - Récupération d'un livre", id, withAuteur);

        Livre livre = withAuteur ?
                livreRepository.findByIdWithAuteur(id).orElseThrow(() ->
                        new ResourceNotFoundException("Livre", id)) :
                livreRepository.findById(id).orElseThrow(() ->
                        new ResourceNotFoundException("Livre", id));

        return ResponseEntity.ok(livre);
    }

    @PostMapping
    public ResponseEntity<Livre> createLivre(@Valid @RequestBody Livre livre) {
        logger.info("POST /api/livres - Création d'un livre: {}", livre.getTitre());

        Livre saved = livreRepository.save(livre);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livre> updateLivre(@PathVariable Long id,
                                             @Valid @RequestBody Livre livre) {
        logger.info("PUT /api/livres/{} - Mise à jour d'un livre", id);

        if (!livreRepository.existsById(id)) {
            throw new ResourceNotFoundException("Livre", id);
        }

        livre.setId(id);
        Livre updated = livreRepository.save(livre);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        logger.info("DELETE /api/livres/{} - Suppression d'un livre", id);

        if (!livreRepository.existsById(id)) {
            throw new ResourceNotFoundException("Livre", id);
        }

        livreRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/auteur/{auteurId}")
    public ResponseEntity<List<Livre>> getLivresByAuteurId(@PathVariable Long auteurId) {
        logger.info("GET /api/livres/auteur/{} - Filtrage par auteur", auteurId);

        List<Livre> livres = livreRepository.findByAuteurId(auteurId);
        return ResponseEntity.ok(livres);
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<Livre> getLivreByIsbn(@PathVariable String isbn) {
        logger.info("GET /api/livres/isbn/{} - Recherche par ISBN", isbn);

        Livre livre = livreRepository.findByIsbn(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("Livre", "ISBN", isbn));

        return ResponseEntity.ok(livre);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Livre>> searchLivres(@RequestParam String titre) {
        logger.info("GET /api/livres/search?titre={} - Recherche de livres", titre);

        List<Livre> livres = livreRepository.searchByTitre(titre);
        return ResponseEntity.ok(livres);
    }

    @GetMapping("/recents")
    public ResponseEntity<List<Livre>> getLivresRecents(@RequestParam int annee) {
        logger.info("GET /api/livres/recents?annee={} - Livres récents", annee);

        List<Livre> livres = livreRepository.findByAnneePublicationGreaterThan(annee);
        return ResponseEntity.ok(livres);
    }

    @GetMapping("/statistiques")
    public ResponseEntity<List<Map<String, Object>>> getStatistiques() {
        logger.info("GET /api/livres/statistiques - Statistiques des livres");

        List<Map<String, Object>> stats = livreRepository.countLivresParAuteur();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countLivres() {
        logger.info("GET /api/livres/count - Comptage des livres");

        long count = livreRepository.count();
        return ResponseEntity.ok(count);
    }
}

