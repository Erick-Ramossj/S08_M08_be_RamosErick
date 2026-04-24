package com.soundwave.soundwave_api.controller;

import com.soundwave.soundwave_api.model.Cancion;
import com.soundwave.soundwave_api.service.CancionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/canciones")
@CrossOrigin(origins = "http://localhost:4200")
public class CancionController {

    @Autowired
    private CancionService service;

    @GetMapping
    public List<Cancion> listar() {
        return service.listar();
    }

    @PostMapping
    public Cancion crear(@RequestBody Cancion c) {
        return service.guardar(c);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cancion> actualizar(@PathVariable Integer id, @RequestBody Cancion c) {
        return service.buscarPorId(id)
                .map(existing -> ResponseEntity.ok(service.actualizar(id, c)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}