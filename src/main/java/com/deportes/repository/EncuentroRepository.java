package com.deportes.repository;

import com.deportes.model.Encuentro;
import com.deportes.model.Deporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EncuentroRepository extends JpaRepository<Encuentro, Long> {
    List<Encuentro> findByDeporte(Deporte deporte);
}
