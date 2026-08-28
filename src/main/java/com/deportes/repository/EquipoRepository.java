package com.deportes.repository;

import com.deportes.model.Equipo;
import com.deportes.model.Deporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    List<Equipo> findByDeporte(Deporte deporte);
}
