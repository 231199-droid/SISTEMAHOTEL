package com.unamba.backend_tareas.service;

import com.unamba.backend_tareas.model.Habitacion;
import com.unamba.backend_tareas.model.Reserva;
import com.unamba.backend_tareas.repository.HabitacionRepository; // Importante
import com.unamba.backend_tareas.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepository;
    private final HabitacionRepository habitacionRepository; // Añadido

    // Inyectamos ambos repositorios
    public ReservaService(ReservaRepository reservaRepository, HabitacionRepository habitacionRepository) {
        this.reservaRepository = reservaRepository;
        this.habitacionRepository = habitacionRepository;
    }

    public List<Reserva> listar() {
        return reservaRepository.findAll();
    }

    public Reserva guardar(Reserva r) {
        // 1. Validar que la habitación exista y traer sus datos completos
        Habitacion habitacionCompleta = habitacionRepository.findById(r.getHabitacion().getIdHabitacion())
                .orElseThrow(() -> new RuntimeException("Error: La habitación con ID " + 
                        r.getHabitacion().getIdHabitacion() + " no existe."));

        // 2. Calcular noches
        long noches = ChronoUnit.DAYS.between(r.getFechaInicio(), r.getFechaFin());
        if (noches <= 0) noches = 1; // Evita cobrar 0 o negativo
        r.setNoches((int) noches);

        // 3. Obtener precio desde la habitación que acabamos de traer de la BD
        // Ahora sí, habitacionCompleta tiene el TipoHabitacion cargado
        double precioNoche = habitacionCompleta.getTipoHabitacion().getPrecioNoche();
        r.setPrecioNoche(precioNoche);

        // 4. Calcular total
        r.setTotal(precioNoche * noches);
        
        // 5. Asignar la habitación completa al objeto reserva para que se guarde la relación
        r.setHabitacion(habitacionCompleta);

        return reservaRepository.save(r);
    }

    public void eliminar(Integer id) {
        reservaRepository.deleteById(id);
    }

    public Reserva buscarPorId(Integer id) {
        return reservaRepository.findById(id).orElse(null);
    }
}