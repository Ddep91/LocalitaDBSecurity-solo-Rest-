package com.azienda.progettoRestLocalitaDBSecurity.exec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
// Aggiorna tutti i basePackages aggiungendo "Security" o il nome esatto del tuo nuovo package
@ComponentScan(basePackages = "com.azienda.progettoRestLocalitaDBSecurity")
@EnableJpaRepositories(basePackages = "com.azienda.progettoRestLocalitaDBSecurity.repository")
@EntityScan(basePackages = "com.azienda.progettoRestLocalitaDBSecurity.model")
public class ProgettoRestLocalitaApplicationDBSecurity {

	public static void main(String[] args) {
		SpringApplication.run(ProgettoRestLocalitaApplicationDBSecurity.class, args);

		System.out.println("\n-------------------------------------------------------");
		System.out.println("--- API REST Località con Database SECURITY avviata! ---");
		System.out.println("Swagger UI: http://localhost:8080/swagger-ui/index.html");
		System.out.println("-------------------------------------------------------\n");
	}
}