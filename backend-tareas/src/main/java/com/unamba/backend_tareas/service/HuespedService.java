package com.unamba.backend_tareas.service;

import com.unamba.backend_tareas.model.Huesped;
import com.unamba.backend_tareas.repository.HuespedRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HuespedService {
    private final HuespedRepository huespedRepository;

    public HuespedService(HuespedRepository huespedRepository) {
        this.huespedRepository = huespedRepository;
    }

    public List<Huesped> listar() {
        return huespedRepository.findAll();
    }

    public Huesped guardar(Huesped h) {
        return huespedRepository.save(h);
    }

    public void eliminar(Integer id) {
        huespedRepository.deleteById(id);
    }
}
