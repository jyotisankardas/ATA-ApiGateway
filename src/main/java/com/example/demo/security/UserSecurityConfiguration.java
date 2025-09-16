package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration


public class UserSecurityConfiguration {

	@Bean
	public JwtAuthndicator jwtAuthenticationFilter(Jwtutill jwtUtil) {
		System.out.println("2");
		return new JwtAuthndicator(jwtUtil);
	}

//	@Bean
//	SecurityFilterChain filterChain(ServerHttpSecurity http, JwtAuthndicator jwtAuthenticationFilter) throws Exception {
//		System.out.println("3");
//		http.csrf(csrf -> csrf.disable())
//				//.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//				.authorizeExchange(auth -> auth.pathMatchers("/customer/login/**", "/customer/customerregiseter").permitAll()
////						.requestMatchers(
////								 "/swagger-ui.html",
////						            "/swagger-ui/**",
////						            "/v3/api-docs/**"
////
////							).permitAll()
//
//						//.anyExchange("/customer/createbookingbycustomer").authenticated()
//						// .anyRequest().hasRole("ADMIN"))
//						.anyExchange().authenticated())
//				// .addFilterAfter(jwtUsernamePwdFilter,
//				// UsernamePasswordAuthenticationFilter.class)
//				.addFilterAt(jwtAuthenticationFilter,SecurityWebFiltersOrder.AUTHENTICATION);
//
//		// .formLogin(Customizer.withDefaults());
//		return http.build();
//
//	}
	
	@Configuration
	@EnableWebFluxSecurity
	public class SecurityConfig {

	    @Bean
	    public SecurityWebFilterChain filterChain(ServerHttpSecurity http, JwtAuthndicator jwtAuthenticationFilter) {
	        System.out.println("3");

	        return http
	            .csrf(csrf -> csrf.disable())
	            .authorizeExchange(auth -> auth
	                .pathMatchers(
	                    "/customer/login/**",
	                    "/customer/customerregiseter",
	                    "/swagger-ui.html",
	                    "/swagger-ui/**",
	                    "/v3/api-docs/**"
	                ).permitAll()
	                .anyExchange().authenticated()
	            )
	            .addFilterAt(jwtAuthenticationFilter, SecurityWebFiltersOrder.AUTHENTICATION)
	            //.httpBasic(Customizer.withDefaults())
	            .build();
	    }
	}

	@Bean
	public Jwtutill jwtUtil() {
		return new Jwtutill();
	}

}
