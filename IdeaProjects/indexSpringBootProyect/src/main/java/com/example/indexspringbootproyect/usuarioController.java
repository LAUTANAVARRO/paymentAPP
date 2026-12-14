package com.example.indexspringbootproyect;

import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;



@RestController
@RequestMapping("/api/usuarios")

class usuarioController {
    private final Map<Long, usuario> usuarios = new ConcurrentHashMap<>();
    private final AtomicLong contador = new AtomicLong();

    @GetMapping
    public Collection<usuario> listar() {
        return usuarios.values();

    }



    @GetMapping("/{id}")
    public ResponseEntity<usuario> obtener(@PathVariable Long id) {
        usuario u = usuarios.get(id);
        return u != null ? ResponseEntity.ok(u) : ResponseEntity.notFound().build();
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public usuario crear(@RequestBody usuario nueva) {
        Long id = contador.incrementAndGet();
        usuario t = new usuario(id, nueva.nombre(), nueva.rol());
        usuarios.put(id,t);
        return t;
    }


    @PutMapping("/{id}")
    public ResponseEntity<usuario> actualizar(@PathVariable Long id, @RequestBody usuario datos) {
        if (!usuarios.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        usuario actualizada = new usuario(id, datos.nombre(), datos.rol());
        usuarios.put(id, actualizada);
        return ResponseEntity.ok(actualizada);
    }



    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        usuarios.remove(id);
    }

}
