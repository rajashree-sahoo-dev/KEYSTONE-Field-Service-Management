package com.key_stone.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	
//	@Autowired
//	private JwtTokenUtil jwtUtil;
//	
//	@Autowired
//   private final CustomUserDetailsService cusUserDetails; 
	
	
	private final CustomUserDetailsService customUserDetailsService;
	private final JwtTokenUtil jwtUtil;
	
	public SecurityConfig(CustomUserDetailsService customUserDetailsService,JwtTokenUtil jwtUtil ) {
		this.customUserDetailsService=customUserDetailsService;
		this.jwtUtil=jwtUtil;
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return  config.getAuthenticationManager();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	return new BCryptPasswordEncoder();
	}
	
	
	@Bean
	public JwtAuththenticationFilter jwtAuthFilter() {
		return new JwtAuththenticationFilter(customUserDetailsService,jwtUtil);
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http ) throws Exception {
		
		http.csrf(csrf->csrf.disable())
		.sessionManagement(sm->sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(auth->auth
					.requestMatchers(
							"/api/user_auth/register",
							"/api/user_auth/login",
							"/api/user_auth/forgot-password",
							"/api/user_auth/reset-password",
							"/api/user_auth/logout",
							"/auth/**",
							"/api/customers/**",
							"/api/technician/**"
							).permitAll()
					.anyRequest().authenticated())
		.addFilterBefore(jwtAuthFilter(), UsernamePasswordAuthenticationFilter.class);
		
		return http.build();

	}
	
}