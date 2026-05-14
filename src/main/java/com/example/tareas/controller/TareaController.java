package com.example.tareas.controller;

import com.example.tareas.entity.Tarea;
import com.example.tareas.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareaController {

    @Autowired
    private TareaService service;

    // GET
    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Tarea obtener(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // POST
    @PostMapping
    public Tarea crear(@Valid @RequestBody Tarea tarea) {
        return service.crear(tarea);
    }

    // PUT
    @PutMapping("/{id}")
    public Tarea actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Tarea tarea
    ) {
        return service.actualizar(id, tarea);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
