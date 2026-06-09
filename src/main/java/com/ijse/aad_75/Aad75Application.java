package com.ijse.aad_75;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


// 1.) @Configuration - mark as configuration class
// 2.) @ComponentScan - find all our controllers and services
// 3.) @EnableAutoConfiguration - spring automatically configures dependencies

@SpringBootApplication
public class Aad75Application {

	public static void main(String[] args) {
        SpringApplication.run(Aad75Application.class, args);
	}
}
