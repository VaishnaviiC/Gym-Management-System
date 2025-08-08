package com.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.Service.UserService;
import com.jwt.JwtFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	UserService userService;

	@Autowired
	JwtFilter jwtFilter;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(customizer -> customizer.disable());
		http.cors();

		http.authorizeHttpRequests(auth -> {
			auth.anyRequest().permitAll();

//			auth.requestMatchers("/user/**", "/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll();

			// Trainer-only endpoints
//			auth.requestMatchers( "/trainer-mapping/{trainerId}/member-details","/trainer/**").hasRole("TRAINER");
//
//			// Member-only endpoints
//			auth.requestMatchers("/packages/all", "/memberships/enroll", "/workouts/user/**", "/trainer/all", "/trainer-mapping/assign").hasRole("MEMBER");
//
//			// Admin-only endpoints (make sure not to include /trainer/** or /trainer-mapping/** here)
//			auth.requestMatchers("/admin/**", "/packages/**", "/memberships/**", "/workouts/**","trainer/**").hasRole("ADMIN");

//			auth.anyRequest().authenticated();
		});

		http.formLogin(form -> form.disable());

		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

		return http.build();
	}

	@Bean
	public AuthenticationProvider authProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userService);
		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
		return provider;
	}

	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration provider) throws Exception {
		return provider.getAuthenticationManager();
	}

}

