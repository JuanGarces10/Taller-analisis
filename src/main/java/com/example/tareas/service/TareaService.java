package com.example.tareas.service;

import com.example.tareas.entity.EstadoTarea;
import com.example.tareas.entity.Tarea;
import com.example.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository repository;

    // LISTAR
    public List<Tarea> listar() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    public Tarea buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    // CREAR
    public Tarea crear(Tarea tarea) {

        if (tarea.getTitulo() == null || tarea.getTitulo().isEmpty()) {
            throw new RuntimeException("El titulo es obligatorio");
        }

        tarea.setFechaCreacion(LocalDate.now());

        if (tarea.getEstado() == null) {
            tarea.setEstado(EstadoTarea.PENDIENTE);
        }

        return repository.save(tarea);
    }

    // ACTUALIZAR
    public Tarea actualizar(Long id, Tarea nuevaTarea) {

        Tarea tarea = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        // REGLA:
        // No pasar de PENDIENTE a COMPLETADA directamente

        if (tarea.getEstado() == EstadoTarea.PENDIENTE &&
                nuevaTarea.getEstado() == EstadoTarea.COMPLETADA) {

            throw new RuntimeException(
                    "Debe pasar primero por EN_PROCESO"
            );
        }

        tarea.setTitulo(nuevaTarea.getTitulo());
        tarea.setDescripcion(nuevaTarea.getDescripcion());
        tarea.setEstado(nuevaTarea.getEstado());

        return repository.save(tarea);
    }

    // ELIMINAR
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
