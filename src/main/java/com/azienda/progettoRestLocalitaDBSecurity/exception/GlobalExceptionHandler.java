package com.azienda.progettoRestLocalitaDBSecurity.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 1. Gestione errori di validazione (es. @NotBlank, @NotNull nel DTO)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, String> handleMethodArgumentException(MethodArgumentNotValidException e) {
		Map<String, String> result = new HashMap<>();
		e.getBindingResult().getFieldErrors().forEach(oe -> {
			result.put(oe.getField(), oe.getDefaultMessage());
		});
		return result;
	}

	// 2. Gestione violazioni dei vincoli (es. parametri diretti nel Controller)
	@ExceptionHandler(ConstraintViolationException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, String> handleConstraintViolationException(ConstraintViolationException e) {
		Map<String, String> result = new HashMap<>();
		e.getConstraintViolations().forEach(ce -> {
			result.put(ce.getPropertyPath().toString(), ce.getMessage());
		});
		return result;
	}

	// 3. Gestione "Risorsa non trovata" (es. quando cerchi un ID che non esiste)
	// 3. Gestione corretta di "Risorsa non trovata" con lo status HTTP originale
	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<Map<String, String>> handleResponseStatusException(ResponseStatusException e) {
		Map<String, String> result = new HashMap<>();
		result.put("errore", e.getReason());
		// .getStatusCode() recupera il 404 che abbiamo impostato nel Service!
		return new ResponseEntity<>(result, e.getStatusCode());
	}

	// 4. Gestione errori generici (Il paracadute finale)
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public String handleException(Exception e) {
		return "Errore imprevisto: " + e.getMessage();
	}
}