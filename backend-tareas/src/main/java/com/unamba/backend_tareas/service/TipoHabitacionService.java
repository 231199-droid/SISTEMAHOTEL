package com.unamba.backend_tareas.service;

import com.unamba.backend_tareas.model.TipoHabitacion;
import com.unamba.backend_tareas.repository.TipoHabitacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoHabitacionService {
    private final TipoHabitacionRepository tipoHabitacionRepository;

    public TipoHabitacionService(TipoHabitacionRepository tipoHabitacionRepository) {
        this.tipoHabitacionRepository = tipoHabitacionRepository;
    }

    public List<TipoHabitacion> listar() {
        return tipoHabitacionRepository.findAll();
    }

    public TipoHabitacion guardar(TipoHabitacion tipo) {
        return tipoHabitacionRepository.save(tipo);
    }

    public void eliminar(Integer id) {
        tipoHabitacionRepository.deleteById(id);
    }
}
