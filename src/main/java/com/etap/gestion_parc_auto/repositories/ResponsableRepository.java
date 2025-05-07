package com.etap.gestion_parc_auto.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.Responsable;

@Repository
public interface ResponsableRepository extends JpaRepository<Responsable, Long> {
    Optional<Responsable> findByLogin(String login);
    Optional<Responsable> findByNumTel(String numTel);
    Optional<Responsable> findByNmu(String nmu);
}
