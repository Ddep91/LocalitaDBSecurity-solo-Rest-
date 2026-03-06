package com.azienda.progettoRestLocalitaDBSecurity.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // Dice a Spring che questa classe è una tabella del DB
@Table(name = "localita") // Opzionale: specifica il nome della tabella
public class Localita {

	@Id // Definisce la chiave primaria
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Attiva l'AUTO_INCREMENT di MySQL
	private Integer id;

	private String nome;
	private Double temperatura;

	// Costruttore vuoto (OBBLIGATORIO per JPA)
	public Localita() {
		super();
	}

	// Costruttore completo
	public Localita(Integer id, String nome, Double temperatura) {
		this.id = id;
		this.nome = nome;
		this.temperatura = temperatura;
	}

	// Getter e Setter (Rimaniamo con quelli che hai già)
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

	@Override
	public String toString() {
		return "Localita [id=" + id + ", nome=" + nome + ", temperatura=" + temperatura + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Localita other = (Localita) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}
}