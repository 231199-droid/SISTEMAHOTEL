package com.unamba.backend_tareas.controller;

import com.unamba.backend_tareas.model.Huesped;
import com.unamba.backend_tareas.service.HuespedService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/huespedes")
@CrossOrigin(origins = "*")
public class HuespedController {
    private final HuespedService huespedService;

    public HuespedController(HuespedService huespedService) {
        this.huespedService = huespedService;
    }

    @GetMapping
    public List<Huesped> listar() {
        return huespedService.listar();
    }

    @PostMapping
    public Huesped guardar(@RequestBody Huesped h) {
        return huespedService.guardar(h);
    }

    @PutMapping("/{id}")
    public Huesped actualizar(@PathVariable Integer id, @RequestBody Huesped h) {
        h.setIdHuesped(id);
        return huespedService.guardar(h);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        huespedService.eliminar(id);
    }
}
