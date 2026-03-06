package com.azienda.progettoRestLocalitaDBSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.azienda.progettoRestLocalitaDBSecurity.model.Localita;

@Repository
public interface LocalitaRepository extends JpaRepository<Localita, Integer> {
	// Ereditando da JpaRepository, ho già pronti i metodi:
	// save(), findAll(), findById(), deleteById(), ecc.
}