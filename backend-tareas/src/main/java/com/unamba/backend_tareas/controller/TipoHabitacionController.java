package com.unamba.backend_tareas.controller;

import com.unamba.backend_tareas.model.TipoHabitacion;
import com.unamba.backend_tareas.service.TipoHabitacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-habitacion")
@CrossOrigin(origins = "*")
public class TipoHabitacionController {
    private final TipoHabitacionService tipoHabitacionService;

    public TipoHabitacionController(TipoHabitacionService tipoHabitacionService) {
        this.tipoHabitacionService = tipoHabitacionService;
    }

    @GetMapping
    public List<TipoHabitacion> listar() {
        return tipoHabitacionService.listar();
    }

    @PostMapping
    public TipoHabitacion guardar(@RequestBody TipoHabitacion tipo) {
        return tipoHabitacionService.guardar(tipo);
    }

    @PutMapping("/{id}")
    public TipoHabitacion actualizar(@PathVariable Integer id, @RequestBody TipoHabitacion tipo) {
        tipo.setIdTipo(id);
        return tipoHabitacionService.guardar(tipo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        tipoHabitacionService.eliminar(id);
    }
}
