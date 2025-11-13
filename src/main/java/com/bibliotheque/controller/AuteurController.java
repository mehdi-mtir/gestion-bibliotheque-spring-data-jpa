package com.bibliotheque.controller;

import com.bibliotheque.exception.ResourceNotFoundException;
import com.bibliotheque.model.Auteur;
import com.bibliotheque.model.Livre;
import com.bibliotheque.repository.AuteurRepository;
import com.bibliotheque.service.BibliothequeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auteurs")
@CrossOrigin(origins = "*")
public class AuteurController {

    private static final Logger logger = LoggerFactory.getLogger(AuteurController.class);

    private final AuteurRepository auteurRepository;
    private final BibliothequeService bibliothequeService;

    public AuteurController(AuteurRepository auteurRepository,
                            BibliothequeService bibliothequeService) {
        this.auteurRepository = auteurRepository;
        this.bibliothequeService = bibliothequeService;
    }

    @GetMapping
    public ResponseEntity<List> getAllAuteurs() {
        logger.info("GET /api/auteurs - Récupération de tous les auteurs");
        List auteurs = auteurRepository.findAll();
        return ResponseEntity.ok(auteurs);
    }

    @GetMapping("/{id}")
    public ResponseEntity getAuteurById(@PathVariable Long id) {
        logger.info("GET /api/auteurs/{} - Récupération d'un auteur", id);

        Auteur auteur = auteurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Auteur", id));

        return ResponseEntity.ok(auteur);
    }

    @PostMapping
    public ResponseEntity createAuteur(@Valid @RequestBody Auteur auteur) {
        logger.info("POST /api/auteurs - Création d'un auteur: {}", auteur.getNomComplet());

        Auteur saved = auteurRepository.save(auteur);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity updateAuteur(@PathVariable Long id,
                                       @Valid @RequestBody Auteur auteur) {
        logger.info("PUT /api/auteurs/{} - Mise à jour d'un auteur", id);

        if (!auteurRepository.existsById(id)) {
            throw new ResourceNotFoundException("Auteur", id);
        }

        auteur.setId(id);
        Auteur updated = auteurRepository.save(auteur);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteAuteur(@PathVariable Long id) {
        logger.info("DELETE /api/auteurs/{} - Suppression d'un auteur", id);

        if (!auteurRepository.existsById(id)) {
            throw new ResourceNotFoundException("Auteur", id);
        }

        auteurRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/nationalite/{nationalite}")
    public ResponseEntity<List> getAuteursByNationalite(
            @PathVariable String nationalite) {
        logger.info("GET /api/auteurs/nationalite/{} - Filtrage par nationalité", nationalite);

        List auteurs = auteurRepository.findByNationalite(nationalite);
        return ResponseEntity.ok(auteurs);
    }

    @GetMapping("/search")
    public ResponseEntity<List> searchAuteurs(@RequestParam String keyword) {
        logger.info("GET /api/auteurs/search?keyword={} - Recherche d'auteurs", keyword);

        List auteurs = auteurRepository.searchByKeyword(keyword);
        return ResponseEntity.ok(auteurs);
    }


    @GetMapping("/count")
    public ResponseEntity countAuteurs() {
        logger.info("GET /api/auteurs/count - Comptage des auteurs");

        long count = auteurRepository.count();
        return ResponseEntity.ok(count);
    }
}
