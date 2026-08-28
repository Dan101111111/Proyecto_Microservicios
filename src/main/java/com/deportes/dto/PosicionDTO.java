package com.deportes.dto;

import com.deportes.model.Equipo;
import lombok.Data;

@Data
public class PosicionDTO implements Comparable<PosicionDTO> {
    private Equipo equipo;
    private int puntos;
    private int partidosJugados;
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;
    private int golesFavor;
    private int golesContra;

    public PosicionDTO(Equipo equipo) {
        this.equipo = equipo;
    }

    public int getDiferenciaGoles() {
        return golesFavor - golesContra;
    }

    @Override
    public int compareTo(PosicionDTO o) {
        // Ordenar primero por puntos (descendente)
        if (this.puntos != o.puntos) {
            return Integer.compare(o.puntos, this.puntos);
        }
        // Luego por diferencia de goles (descendente)
        if (this.getDiferenciaGoles() != o.getDiferenciaGoles()) {
            return Integer.compare(o.getDiferenciaGoles(), this.getDiferenciaGoles());
        }
        // Finalmente por goles a favor
        return Integer.compare(o.golesFavor, this.golesFavor);
    }
}
