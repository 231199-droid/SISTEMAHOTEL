package com.unamba.backend_tareas.repository;

import com.unamba.backend_tareas.model.Huesped;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HuespedRepository extends JpaRepository<Huesped, Integer> {
}
