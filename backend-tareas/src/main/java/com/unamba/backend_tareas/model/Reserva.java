package com.unamba.backend_tareas.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "reserva")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idReserva;

    @ManyToOne
    @JoinColumn(name = "id_huesped")
    private Huesped huesped;

    @ManyToOne
    @JoinColumn(name = "id_habitacion")
    private Habitacion habitacion;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer noches;
    private Double precioNoche;
    private Double total;

    public Reserva() {}

    // Lógica de cálculo automático requerida por el examen (3 pts)
    @PrePersist
    @PreUpdate
    public void calcularTotales() {
        if (fechaInicio != null && fechaFin != null && habitacion != null && habitacion.getTipoHabitacion() != null) {
            // El examen dice: "fecha de salida no se cobra" -> DAYS.between es perfecto
            this.noches = (int) ChronoUnit.DAYS.between(fechaInicio, fechaFin);
            if (this.noches <= 0) this.noches = 1; // Mínimo una noche por seguridad
            
            this.precioNoche = habitacion.getTipoHabitacion().getPrecioNoche();
            this.total = this.noches * this.precioNoche;
        }
    }

    // Getters y Setters
    public Integer getIdReserva() { return idReserva; }
    public void setIdReserva(Integer idReserva) { this.idReserva = idReserva; }
    public Huesped getHuesped() { return huesped; }
    public void setHuesped(Huesped huesped) { this.huesped = huesped; }
    public Habitacion getHabitacion() { return habitacion; }
    public void setHabitacion(Habitacion habitacion) { this.habitacion = habitacion; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public Integer getNoches() { return noches; }
    public void setNoches(Integer noches) { this.noches = noches; }
    public Double getPrecioNoche() { return precioNoche; }
    public void setPrecioNoche(Double precioNoche) { this.precioNoche = precioNoche; }
    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}