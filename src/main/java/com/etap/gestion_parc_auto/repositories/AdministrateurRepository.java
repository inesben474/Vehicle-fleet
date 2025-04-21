package com.etap.gestion_parc_auto.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etap.gestion_parc_auto.models.Administrateur;

@Repository
public interface AdministrateurRepository extends JpaRepository<Administrateur, Long> {
    Optional<Administrateur> findByLogin(String login);
    Optional<Administrateur> findByNumTel(String numTel);
}
