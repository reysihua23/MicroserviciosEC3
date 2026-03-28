package com.example.ms_estadisticas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MsEstadisticasApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsEstadisticasApplication.class, args);
		System.out.println("=".repeat(60));
		System.out.println("MICROSERVICIO DE ESTADÍSTICAS corriendo en el puerto 8084");
		System.out.println("=".repeat(60));
	}
}