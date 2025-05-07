package com.etap.gestion_parc_auto.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etap.gestion_parc_auto.models.Chauffeur;
import com.etap.gestion_parc_auto.models.Personnel;
import com.etap.gestion_parc_auto.models.enums.TypePersonnel;

@Repository
public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
    Optional<Personnel> findByLogin(String login);
    Optional<Personnel> findByNumTel(String numTel);
    List<Personnel> findByTypePersonnel(TypePersonnel typePersonnel);
    Optional<Personnel> findByNmu(String nmu);
}
