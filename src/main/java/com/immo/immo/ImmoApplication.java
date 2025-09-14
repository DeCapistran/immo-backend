package com.immo.immo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.immo.immo.modele")
public class ImmoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ImmoApplication.class, args);
	}

}
