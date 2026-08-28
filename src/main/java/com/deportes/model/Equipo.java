package com.deportes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Equipo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String escudoUrl; // opcional, para la estetica visual
    
    @Enumerated(EnumType.STRING)
    private Deporte deporte;

    public Equipo(String nombre, String escudoUrl, Deporte deporte) {
        this.nombre = nombre;
        this.escudoUrl = escudoUrl;
        this.deporte = deporte;
    }
}
