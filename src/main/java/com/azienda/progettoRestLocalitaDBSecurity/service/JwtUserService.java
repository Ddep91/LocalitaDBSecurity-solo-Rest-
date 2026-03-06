package com.azienda.progettoRestLocalitaDBSecurity.service;

import java.util.Arrays;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class JwtUserService implements UserDetailsService {

	private final BCryptPasswordEncoder passwordEncoder;

	// Iniettiamo il passwordEncoder definito nella WebSecurityConfig
	public JwtUserService(BCryptPasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// Utente Standard
		if ("user".equals(username)) {
			return new User("user", passwordEncoder.encode("password123"),
					Arrays.asList(new SimpleGrantedAuthority("ROLE_USR")));
		}

		// Utente Admin
		if ("admin".equals(username)) {
			return new User("admin", passwordEncoder.encode("admin123"),
					Arrays.asList(new SimpleGrantedAuthority("ROLE_USR"), new SimpleGrantedAuthority("ROLE_ADM")));
		}

		throw new UsernameNotFoundException("Utente non trovato con username: " + username);
	}
}