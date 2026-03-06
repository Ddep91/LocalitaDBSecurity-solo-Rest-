package com.azienda.progettoRestLocalitaDBSecurity.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Import fondamentale
import org.springframework.web.server.ResponseStatusException;

import com.azienda.progettoRestLocalitaDBSecurity.model.Localita;
import com.azienda.progettoRestLocalitaDBSecurity.repository.LocalitaRepository;

@Service
@Transactional // Applica la transazione a tutti i metodi della classe
public class LocalitaService {

	@Autowired
	private LocalitaRepository repository;

	// 1. Elenco completo
	public List<Localita> findAll() {
		return repository.findAll();
	}

	// 2. Ricerca per ID
	public Localita findById(Integer id) {
		Localita l = repository.findById(id).orElse(null);
		if (l == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ID: " + id + " non trovato");
		}
		return l;
	}

	// 3. Ricerca per Nome
	public Localita findByNome(String nome) {
		List<Localita> tutte = repository.findAll();
		for (Localita l : tutte) {
			if (l.getNome().equalsIgnoreCase(nome)) {
				return l;
			}
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Località con nome " + nome + " non trovata");
	}

	// 4. Filtro temperatura inferiore
	public List<Localita> findTempInferiore(Double temp) {
		List<Localita> tutte = repository.findAll();
		List<Localita> filtrate = new ArrayList<>();
		for (Localita l : tutte) {
			if (l.getTemperatura() < temp) {
				filtrate.add(l);
			}
		}
		return filtrate;
	}

	// 5. Filtro temperatura superiore
	public List<Localita> findTempSuperiore(Double temp) {
		List<Localita> tutte = repository.findAll();
		List<Localita> filtrate = new ArrayList<>();
		for (Localita l : tutte) {
			if (l.getTemperatura() > temp) {
				filtrate.add(l);
			}
		}
		return filtrate;
	}

	// 6. Inserimento
	public Localita insert(Localita l) {
		return repository.save(l);
	}

	// 7. Aggiornamento Completo
	public Localita update(Integer id, Localita nuovaLocalita) {
		Localita esistente = findById(id);
		esistente.setNome(nuovaLocalita.getNome());
		esistente.setTemperatura(nuovaLocalita.getTemperatura());
		return repository.save(esistente);
	}

	// 8. Aggiornamento Parziale (Patch)
	public Localita patch(Integer id, Localita datiParziali) {
		Localita esistente = findById(id);
		if (datiParziali.getNome() != null) {
			esistente.setNome(datiParziali.getNome());
		}
		if (datiParziali.getTemperatura() != null) {
			esistente.setTemperatura(datiParziali.getTemperatura());
		}
		return repository.save(esistente);
	}

	// 9. Cancellazione per ID
	public void delete(Integer id) {
		if (!repository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ID non esistente");
		}
		repository.deleteById(id);
	}

	// 10. Cancellazione massiva temperatura inferiore
	public void deleteTempInferiore(Double temp) {
		List<Localita> daCancellare = findTempInferiore(temp);
		for (Localita l : daCancellare) {
			repository.delete(l);
		}
	}

	// 11. Cancellazione massiva temperatura superiore
	public void deleteTempSuperiore(Double temp) {
		List<Localita> daCancellare = findTempSuperiore(temp);
		for (Localita l : daCancellare) {
			repository.delete(l);
		}
	}
}