package com.unamba.backend_tareas.controller;

import com.unamba.backend_tareas.model.Habitacion;
import com.unamba.backend_tareas.service.HabitacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
@CrossOrigin(origins = "*")
public class HabitacionController {
    private final HabitacionService habitacionService;

    public HabitacionController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    @GetMapping
    public List<Habitacion> listar() {
        return habitacionService.listar();
    }

    @PostMapping
    public Habitacion guardar(@RequestBody Habitacion h) {
        return habitacionService.guardar(h);
    }

    @PutMapping("/{id}")
    public Habitacion actualizar(@PathVariable Integer id, @RequestBody Habitacion h) {
        h.setIdHabitacion(id);
        return habitacionService.guardar(h);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        habitacionService.eliminar(id);
    }
}
