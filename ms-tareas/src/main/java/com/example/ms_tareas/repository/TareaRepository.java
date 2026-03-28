package com.example.ms_tareas.repository;

import com.example.ms_tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {
    private final ConcurrentHashMap<Long, Tarea> tareas = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Tarea> findAll() {
        return new ArrayList<>(tareas.values());
    }

    public List<Tarea> findByUsuario(String usuario) {
        return tareas.values().stream()
                .filter(t -> t.getUsuario().equals(usuario))
                .toList();
    }

    public Optional<Tarea> findById(Long id) {
        return Optional.ofNullable(tareas.get(id));
    }

    public Tarea save(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(idGenerator.getAndIncrement());
        }
        tareas.put(tarea.getId(), tarea);
        return tarea;
    }

    public void deleteById(Long id) {
        tareas.remove(id);
    }

    public boolean existsById(Long id) {
        return tareas.containsKey(id);
    }
}