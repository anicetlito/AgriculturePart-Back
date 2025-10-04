package com.agriculture.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
	
	private final BCryptPasswordEncoder bCryptPasswordEncoder;

	public SecurityConfiguration(BCryptPasswordEncoder bCryptPasswordEncoder) {
		this.bCryptPasswordEncoder = bCryptPasswordEncoder;
	}



	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
		return 
				httpSecurity
				     .csrf(AbstractHttpConfigurer::disable)
				     .authorizeHttpRequests(
				    		 authorize ->
				    		 authorize.requestMatchers(HttpMethod.POST,"/users/**").permitAll()
				    		          .requestMatchers(HttpMethod.GET,"/users/**").permitAll()
				    		          .requestMatchers(HttpMethod.PUT,"/users/**").permitAll()
				    		          .requestMatchers(HttpMethod.DELETE,"/users/**").permitAll()
				    		          .anyRequest().authenticated()
				     )
		              .build();
		
	}
	
}
