package com.example.ms_tareas.controller;

import com.example.ms_tareas.model.Tarea;
import com.example.ms_tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    @Autowired
    private TareaRepository tareaRepository;

    // Listar todas las tareas del usuario autenticado

    @GetMapping
    public List<Tarea> listarTareas() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return tareaRepository.findByUsuario(username);
    }

    // Obtener una tarea específica por ID

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerTarea(@PathVariable Long id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        return tareaRepository.findById(id)
                .filter(tarea -> tarea.getUsuario().equals(username))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear una nueva tarea

    @PostMapping
    public Tarea crearTarea(@RequestBody Tarea tarea) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        tarea.setUsuario(username);
        tarea.setCompletada(false);
        return tareaRepository.save(tarea);
    }

    // Actualizar una tarea existente

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(@PathVariable Long id, @RequestBody Tarea tareaActualizada) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        return tareaRepository.findById(id)
                .filter(tarea -> tarea.getUsuario().equals(username))
                .map(tarea -> {
                    tarea.setTitulo(tareaActualizada.getTitulo());
                    tarea.setDescripcion(tareaActualizada.getDescripcion());
                    tarea.setCompletada(tareaActualizada.isCompletada());
                    return ResponseEntity.ok(tareaRepository.save(tarea));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar una tarea

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        return tareaRepository.findById(id)
                .filter(tarea -> tarea.getUsuario().equals(username))
                .map(tarea -> {
                    tareaRepository.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Marcar tarea como completada

    @PatchMapping("/{id}/completar")
    public ResponseEntity<Tarea> completarTarea(@PathVariable Long id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        return tareaRepository.findById(id)
                .filter(tarea -> tarea.getUsuario().equals(username))
                .map(tarea -> {
                    tarea.setCompletada(true);
                    return ResponseEntity.ok(tareaRepository.save(tarea));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    //Marcar tarea como pendiente

    @PatchMapping("/{id}/pendiente")
    public ResponseEntity<Tarea> pendienteTarea(@PathVariable Long id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        return tareaRepository.findById(id)
                .filter(tarea -> tarea.getUsuario().equals(username))
                .map(tarea -> {
                    tarea.setCompletada(false);
                    return ResponseEntity.ok(tareaRepository.save(tarea));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}