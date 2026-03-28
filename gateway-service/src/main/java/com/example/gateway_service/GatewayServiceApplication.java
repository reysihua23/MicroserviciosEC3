package com.example.gateway_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class GatewayServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayServiceApplication.class, args);
		System.out.println("=".repeat(60));
		System.out.println("API GATEWAY corriendo en el puerto 8081");
		System.out.println("=".repeat(60));
	}


	//Endpoint de fallback para cuando el servicio de usuarios no está disponible

	@GetMapping("/fallback/usuarios")
	public Mono<Map<String, Object>> usuariosFallback() {
		Map<String, Object> fallback = new HashMap<>();
		fallback.put("status", "ERROR");
		fallback.put("message", "El servicio de usuarios no está disponible en este momento");
		fallback.put("timestamp", System.currentTimeMillis());
		return Mono.just(fallback);
	}


	 //Endpoint de fallback para cuando el servicio de tareas no está disponible

	@GetMapping("/fallback/tareas")
	public Mono<Map<String, Object>> tareasFallback() {
		Map<String, Object> fallback = new HashMap<>();
		fallback.put("status", "ERROR");
		fallback.put("message", "El servicio de tareas no está disponible en este momento");
		fallback.put("timestamp", System.currentTimeMillis());
		return Mono.just(fallback);
	}

	//Endpoint de fallback para cuando el servicio de estadísticas no está disponible

	@GetMapping("/fallback/estadisticas")
	public Mono<Map<String, Object>> estadisticasFallback() {
		Map<String, Object> fallback = new HashMap<>();
		fallback.put("status", "ERROR");
		fallback.put("message", "El servicio de estadísticas no está disponible en este momento");
		fallback.put("timestamp", System.currentTimeMillis());
		return Mono.just(fallback);
	}


	 //Endpoint de health check

	@GetMapping("/health")
	public Mono<Map<String, String>> health() {
		Map<String, String> health = new HashMap<>();
		health.put("status", "UP");
		health.put("service", "gateway-service");
		return Mono.just(health);
	}
}