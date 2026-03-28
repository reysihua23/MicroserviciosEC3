package com.example.ms_estadisticas.controller;

import com.example.ms_estadisticas.model.Estadisticas;
import com.example.ms_estadisticas.model.Tarea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticaController {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${tareas.service.url}")
    private String tareasServiceUrl;

     //Obtener estadísticas completas del usuario autenticado

    @GetMapping
    public ResponseEntity<Estadisticas> obtenerEstadisticas(@RequestHeader("Authorization") String authHeader) {
        try {
            // Obtener el nombre del usuario desde el contexto de seguridad
            String username = SecurityContextHolder.getContext().getAuthentication().getName();

            // Configurar headers con el token para consumir ms-tareas
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", authHeader);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            // Consumir ms-tareas para obtener todas las tareas del usuario
            ResponseEntity<List<Tarea>> response = restTemplate.exchange(
                    tareasServiceUrl + "/api/tareas",
                    HttpMethod.GET,
                    entity,
                    new ParameterizedTypeReference<List<Tarea>>() {}
            );

            List<Tarea> tareas = response.getBody();

            if (tareas == null) {
                return ResponseEntity.ok(crearEstadisticasVacia(username));
            }

            // Calcular estadísticas
            long total = tareas.size();
            long completadas = tareas.stream()
                    .filter(Tarea::isCompletada)
                    .count();
            long pendientes = total - completadas;
            double porcentaje = total > 0 ? (completadas * 100.0 / total) : 0;

            // Crear objeto de estadísticas
            Estadisticas estadisticas = new Estadisticas(
                    username,
                    total,
                    completadas,
                    pendientes,
                    porcentaje,
                    new java.util.Date()
            );

            return ResponseEntity.ok(estadisticas);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    //Obtener solo el resumen rápido (sin detalles)

    @GetMapping("/resumen")
    public ResponseEntity<Map<String, Object>> obtenerResumen(@RequestHeader("Authorization") String authHeader) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", authHeader);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<List<Tarea>> response = restTemplate.exchange(
                    tareasServiceUrl + "/api/tareas",
                    HttpMethod.GET,
                    entity,
                    new ParameterizedTypeReference<List<Tarea>>() {}
            );

            List<Tarea> tareas = response.getBody();

            long total = tareas != null ? tareas.size() : 0;
            long completadas = tareas != null ? tareas.stream().filter(Tarea::isCompletada).count() : 0;

            Map<String, Object> resumen = Map.of(
                    "usuario", username,
                    "total", total,
                    "completadas", completadas,
                    "pendientes", total - completadas,
                    "progreso", total > 0 ? (completadas * 100 / total) : 0
            );

            return ResponseEntity.ok(resumen);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "No se pudieron obtener las estadísticas"));
        }
    }

    // Obtener productividad (tareas completadas en los últimos días)

    @GetMapping("/productividad")
    public ResponseEntity<Map<String, Object>> obtenerProductividad(@RequestHeader("Authorization") String authHeader) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", authHeader);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<List<Tarea>> response = restTemplate.exchange(
                    tareasServiceUrl + "/api/tareas",
                    HttpMethod.GET,
                    entity,
                    new ParameterizedTypeReference<List<Tarea>>() {}
            );

            List<Tarea> tareas = response.getBody();

            long totalCompletadas = tareas != null ?
                    tareas.stream().filter(Tarea::isCompletada).count() : 0;

            double tasaExito = tareas != null && !tareas.isEmpty() ?
                    (totalCompletadas * 100.0 / tareas.size()) : 0;

            Map<String, Object> productividad = Map.of(
                    "usuario", username,
                    "tareas_completadas", totalCompletadas,
                    "tasa_exito", String.format("%.1f%%", tasaExito),
                    "recomendacion", tasaExito >= 70 ? "¡Excelente productividad!" :
                            (tasaExito >= 40 ? "Buen trabajo, sigue así" : "Intenta completar más tareas")
            );

            return ResponseEntity.ok(productividad);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "No se pudieron obtener las estadísticas de productividad"));
        }
    }

    private Estadisticas crearEstadisticasVacia(String username) {
        return new Estadisticas(username, 0, 0, 0, 0, new java.util.Date());
    }
}