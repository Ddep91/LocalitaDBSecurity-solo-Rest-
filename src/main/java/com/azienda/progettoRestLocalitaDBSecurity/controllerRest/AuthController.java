package com.azienda.progettoRestLocalitaDBSecurity.controllerRest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.azienda.progettoRestLocalitaDBSecurity.dto.JwtRequest;
import com.azienda.progettoRestLocalitaDBSecurity.dto.JwtResponse;
import com.azienda.progettoRestLocalitaDBSecurity.service.JwtUserService;
import com.azienda.progettoRestLocalitaDBSecurity.utils.JwtUtils;

@RestController
public class AuthController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtUtils jwtUtils;

	@Autowired
	private JwtUserService jwtUserService;

	@PostMapping("/loginApi")
	public ResponseEntity<?> createAuthenticationToken(@RequestBody JwtRequest authenticationRequest) throws Exception {

		// Autentica l'utente
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(),
				authenticationRequest.getPassword()));

		// Carica i dettagli dell'utente (incluso il ruolo)
		final UserDetails userDetails = jwtUserService.loadUserByUsername(authenticationRequest.getUsername());

		// Genera il Token
		final String token = jwtUtils.generateToken(userDetails);

		// Restituisce il Token nel DTO Response
		return ResponseEntity.ok(new JwtResponse(token));
	}
}