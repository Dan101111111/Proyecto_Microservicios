package com.deportes.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Encuentro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    private Equipo local;
    
    @ManyToOne
    private Equipo visitante;
    
    private int golesLocal;
    private int golesVisitante;
    
    @Enumerated(EnumType.STRING)
    private Deporte deporte;
    
    private LocalDate fecha;
}
