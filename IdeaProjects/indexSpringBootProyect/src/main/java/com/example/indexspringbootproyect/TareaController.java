package com.example.indexspringbootproyect;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tareas")
class TareaController {

    private final Map<Long, Tarea> tareas = new ConcurrentHashMap<>();
    private final AtomicLong contador = new AtomicLong();

    @GetMapping
    public Collection<Tarea> listar() {
        return tareas.values();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtener(@PathVariable Long id) {
        Tarea t = tareas.get(id);
        return t != null ? ResponseEntity.ok(t) : ResponseEntity.notFound().build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea crear(@RequestBody Tarea nueva) {
        Long id = contador.incrementAndGet();
        Tarea t = new Tarea(id, nueva.titulo(), nueva.completada());
        tareas.put(id, t);
        return t;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(@PathVariable Long id, @RequestBody Tarea datos) {
        if (!tareas.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        Tarea actualizada = new Tarea(id, datos.titulo(), datos.completada());
        tareas.put(id, actualizada);
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        tareas.remove(id);
    }


}
