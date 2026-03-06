package com.azienda.progettoRestLocalitaDBSecurity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class LocalitaDTO {

	// L'ID nel DTO spesso è opzionale (nella creazione lo genera il server)
	private Integer id;

	@NotBlank(message = "Il nome della località non può essere vuoto")
	@Size(min = 2, max = 50, message = "Il nome deve avere tra 2 e 50 caratteri")
	private String nome;

	@NotNull(message = "La temperatura è obbligatoria")
	private Double temperatura;

	public LocalitaDTO() {
	}

	public LocalitaDTO(Integer id, String nome, Double temperatura) {
		this.id = id;
		this.nome = nome;
		this.temperatura = temperatura;
	}

	// Getter e Setter
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}
}