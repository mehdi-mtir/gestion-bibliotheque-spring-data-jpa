package com.bibliotheque.service;

import com.bibliotheque.model.Auteur;
import com.bibliotheque.model.Livre;
import com.bibliotheque.repository.AuteurRepository;
import com.bibliotheque.repository.LivreRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BibliothequeService {

    private final AuteurRepository auteurRepository;
    private final LivreRepository livreRepository;

    public BibliothequeService(AuteurRepository auteurRepository,
                               LivreRepository livreRepository) {
        this.auteurRepository = auteurRepository;
        this.livreRepository = livreRepository;
    }

    // ========== AUTEURS ==========

    public Auteur creerAuteur(Auteur auteur) {
        return auteurRepository.save(auteur);
    }

    @Transactional(readOnly = true)
    public List<Auteur> getTousLesAuteurs() {
        return auteurRepository.findAll(Sort.by("nom", "prenom"));
    }

    @Transactional(readOnly = true)
    public Optional<Auteur> getAuteurById(Long id) {
        return auteurRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Auteur> rechercherAuteurs(String keyword) {
        return auteurRepository.searchByKeyword(keyword);
    }

    public void supprimerAuteur(Long id) {
        auteurRepository.deleteById(id);
        // Les livres sont supprimés automatiquement grâce à cascade = CascadeType.ALL
    }

    // ========== LIVRES ==========

    public Livre creerLivre(Livre livre) {
        return livreRepository.save(livre);
    }

    @Transactional(readOnly = true)
    public List<Livre> getTousLesLivres() {
        // Utiliser JOIN FETCH pour éviter N+1 queries
        return livreRepository.findAllWithAuteur();
    }

    @Transactional(readOnly = true)
    public Optional<Livre> getLivreById(Long id) {
        // Charger le livre avec son auteur
        return livreRepository.findByIdWithAuteur(id);
    }


    @Transactional(readOnly = true)
    public Page<Livre> getLivresAvecPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("titre"));
        return livreRepository.findAll(pageable);
    }

}
