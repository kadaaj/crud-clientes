package com.gabriel.crudclients;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.gabriel.crudclients") // 👈 ADICIONA ISSO
public class CrudClientsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudClientsApplication.class, args);
	}
}