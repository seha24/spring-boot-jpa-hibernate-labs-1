package com.seha.springboot.crud;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootJpaHibernateLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootJpaHibernateLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(){
		return runner -> {
			System.out.println("hello");
		};
	}
}
