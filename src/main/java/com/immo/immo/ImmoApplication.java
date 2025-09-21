package com.immo.immo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@EntityScan(basePackages = "com.immo.immo.modele")
public class ImmoApplication {

	public static void main(String[] args) {

        SpringApplication.run(ImmoApplication.class, args);
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println(encoder.encode("secret123"));
        System.out.println(encoder.matches("secret123", "$2a$10$1H3GSk8Yk2BV6sgnBAJFaOC3/dYv9N9SUQ.ctbDfXG68LlVtYcMOi"));
	}

}
