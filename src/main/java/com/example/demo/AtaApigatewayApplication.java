package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;

@SpringBootApplication
@EnableWebFluxSecurity
public class AtaApigatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(AtaApigatewayApplication.class, args);
	}

}
