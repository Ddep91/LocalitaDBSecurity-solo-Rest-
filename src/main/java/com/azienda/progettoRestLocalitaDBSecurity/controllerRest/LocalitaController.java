package com.azienda.progettoRestLocalitaDBSecurity.controllerRest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.azienda.progettoRestLocalitaDBSecurity.dto.LocalitaDTO;
import com.azienda.progettoRestLocalitaDBSecurity.model.Localita;
import com.azienda.progettoRestLocalitaDBSecurity.service.LocalitaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/localita")
@CrossOrigin(origins = "*")
public class LocalitaController {

	@Autowired
	private LocalitaService localitaService;

	// 1. Elenco completo - ACCESSO: USER, ADMIN
	@GetMapping
	@PreAuthorize("hasAnyRole('ROLE_USR', 'ROLE_ADM')")
	public ResponseEntity<List<Localita>> getAll() {
		return new ResponseEntity<>(localitaService.findAll(), HttpStatus.OK);
	}

	// 2. Ricerca per ID - ACCESSO: USER, ADMIN
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ROLE_USR', 'ROLE_ADM')")
	public ResponseEntity<Localita> getById(@PathVariable Integer id) {
		return new ResponseEntity<>(localitaService.findById(id), HttpStatus.OK);
	}

	// 3. Ricerca per Nome - ACCESSO: USER, ADMIN
	@GetMapping("/cerca/nome/{nome}")
	@PreAuthorize("hasAnyRole('ROLE_USR', 'ROLE_ADM')")
	public ResponseEntity<Localita> getByNome(@PathVariable String nome) {
		return new ResponseEntity<>(localitaService.findByNome(nome), HttpStatus.OK);
	}

	// 4. Filtro temperatura superiore (Min) - ACCESSO: USER, ADMIN
	@GetMapping("/filtro/maggiore-di/{min}")
	@PreAuthorize("hasAnyRole('ROLE_USR', 'ROLE_ADM')")
	public ResponseEntity<List<Localita>> getByTempMin(@PathVariable Double min) {
		return new ResponseEntity<>(localitaService.findTempSuperiore(min), HttpStatus.OK);
	}

	// 5. Filtro temperatura inferiore (Max) - ACCESSO: USER, ADMIN
	@GetMapping("/filtro/minore-di/{max}")
	@PreAuthorize("hasAnyRole('ROLE_USR', 'ROLE_ADM')")
	public ResponseEntity<List<Localita>> getByTempMax(@PathVariable Double max) {
		return new ResponseEntity<>(localitaService.findTempInferiore(max), HttpStatus.OK);
	}

	// 6. Inserimento - ACCESSO: SOLO ADMIN
	@PostMapping
	@PreAuthorize("hasRole('ROLE_ADM')")
	public ResponseEntity<Localita> create(@Valid @RequestBody LocalitaDTO dto) {
		Localita nuova = new Localita(null, dto.getNome(), dto.getTemperatura());
		return new ResponseEntity<>(localitaService.insert(nuova), HttpStatus.CREATED);
	}

	// 7. Aggiornamento Completo (PUT) - ACCESSO: SOLO ADMIN
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ROLE_ADM')")
	public ResponseEntity<Localita> update(@PathVariable Integer id, @Valid @RequestBody LocalitaDTO dto) {
		Localita dati = new Localita(null, dto.getNome(), dto.getTemperatura());
		return new ResponseEntity<>(localitaService.update(id, dati), HttpStatus.OK);
	}

	// 8. Aggiornamento Parziale (PATCH) - ACCESSO: SOLO ADMIN
	@PatchMapping("/{id}")
	@PreAuthorize("hasRole('ROLE_ADM')")
	public ResponseEntity<Localita> patch(@PathVariable Integer id, @RequestBody LocalitaDTO dto) {
		Localita dati = new Localita(null, dto.getNome(), dto.getTemperatura());
		return new ResponseEntity<>(localitaService.patch(id, dati), HttpStatus.OK);
	}

	// 9. Cancellazione singola per ID - ACCESSO: SOLO ADMIN
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ROLE_ADM')")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		localitaService.delete(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	// 10. Cancellazione massiva temperatura inferiore - ACCESSO: SOLO ADMIN
	@DeleteMapping("/cancella/minore-di/{max}")
	@PreAuthorize("hasRole('ROLE_ADM')")
	public ResponseEntity<Void> deleteSottoTemp(@PathVariable Double max) {
		localitaService.deleteTempInferiore(max);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	// 11. Cancellazione massiva temperatura superiore - ACCESSO: SOLO ADMIN
	@DeleteMapping("/cancella/maggiore-di/{min}")
	@PreAuthorize("hasRole('ROLE_ADM')")
	public ResponseEntity<Void> deleteSopraTemp(@PathVariable Double min) {
		localitaService.deleteTempSuperiore(min);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
}
//Modifica effettuata su MASTER - Vince il Master!