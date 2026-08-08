package com.klef.soa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CityProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(CityProjectApplication.class, args);
		System.out.println("Welcome to city");
	}

}
