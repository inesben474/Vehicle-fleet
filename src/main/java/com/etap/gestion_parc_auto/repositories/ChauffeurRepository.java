package com.etap.gestion_parc_auto.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etap.gestion_parc_auto.models.Chauffeur;

@Repository
public interface ChauffeurRepository extends JpaRepository<Chauffeur, Long> {
    Optional<Chauffeur> findByLogin(String login);
    Optional<Chauffeur> findByNumTel(String numTel);
    Optional<Chauffeur> findByNmu(String nmu);
    Optional<Chauffeur> findByNumeroPermis(String numeroPermis);
    List<Chauffeur> findByDateExpirationPermis(LocalDate dateExpirationPermis);
    // ✅ Chauffeurs dont le permis expire bientôt (dans les 15 jours)
     List<Chauffeur> findByDateExpirationPermisBetween(LocalDate start, LocalDate end);

    // ✅ Chauffeurs dont le permis est déjà expiré
    List<Chauffeur> findByDateExpirationPermisBefore(LocalDate date);
}
