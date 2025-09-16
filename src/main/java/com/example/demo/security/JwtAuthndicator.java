package com.example.demo.security;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import reactor.core.publisher.Mono;


public class JwtAuthndicator implements WebFilter  {
 

	private Jwtutill jwtUtil;
	
	   public JwtAuthndicator(Jwtutill jwtUtil) {
		this.jwtUtil=jwtUtil;
	}

	   
		   @Override
		    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
		        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

		        if (authHeader != null && authHeader.startsWith("Bearer ")) {
		            String token = authHeader.substring(7);
		            if (jwtUtil.validateToken(token)) {
		                String username = jwtUtil.getUsername(token);
		                List<String> roles = jwtUtil.getRoles(token);

		                Authentication auth = new UsernamePasswordAuthenticationToken(
		                        username,
		                        null,
		                        roles.stream().map(SimpleGrantedAuthority::new).toList()
		                );

		                return chain.filter(exchange)
		                        .contextWrite(ReactiveSecurityContextHolder.withSecurityContext(Mono.just(new SecurityContextImpl(auth))));
		            }
		        }

		        return chain.filter(exchange);
		    }

	   }
 




 
 