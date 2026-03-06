package com.azienda.progettoRestLocalitaDBSecurity.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Permette l'uso di @PreAuthorize nei controller
public class WebSecurityConfig {

	@Autowired
	private JwtFilter jwtFilter;

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()) // Disabilitato per API REST (usiamo JWT)
				.cors(cors -> cors.disable()) // Opzionale, dipende se hai un frontend separato
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // No
																												// sessioni
																												// su
																												// server
				.authorizeHttpRequests(auth -> auth.requestMatchers("/loginApi").permitAll() // La rotta di login deve
																								// essere pubblica
						.requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll() // Permettiamo Swagger per i
																							// test
						.anyRequest().authenticated() // Tutto il resto richiede il Token
				);

		// Aggiungiamo il nostro filtro JWT prima del filtro standard di Spring
		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}
// Versione 2: Modifica per Test Git