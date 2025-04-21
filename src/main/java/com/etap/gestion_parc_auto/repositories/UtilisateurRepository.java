package com.etap.gestion_parc_auto.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etap.gestion_parc_auto.models.Utilisateur;
import com.etap.gestion_parc_auto.models.enums.Role;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByLogin(String login);
    Optional<Utilisateur> findByNumTel(String numTel);
    List<Utilisateur> findByRole(Role role);
    List<Utilisateur> findByNom(String nom);
    List<Utilisateur> findByPrenom(String prenom);
}
