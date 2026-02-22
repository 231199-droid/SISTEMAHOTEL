package com.unamba.backend_tareas.service;

import com.unamba.backend_tareas.model.Habitacion;
import com.unamba.backend_tareas.repository.HabitacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitacionService {
    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public List<Habitacion> listar() {
        return habitacionRepository.findAll();
    }

    public Habitacion guardar(Habitacion h) {
        return habitacionRepository.save(h);
    }

    public void eliminar(Integer id) {
        habitacionRepository.deleteById(id);
    }
}
