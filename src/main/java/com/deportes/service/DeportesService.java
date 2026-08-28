package com.deportes.service;

import com.deportes.dto.PosicionDTO;
import com.deportes.model.Deporte;
import com.deportes.model.Encuentro;
import com.deportes.model.Equipo;
import com.deportes.repository.EncuentroRepository;
import com.deportes.repository.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DeportesService {

    private final EncuentroRepository encuentroRepository;
    private final EquipoRepository equipoRepository;

    public DeportesService(EncuentroRepository encuentroRepository, EquipoRepository equipoRepository) {
        this.encuentroRepository = encuentroRepository;
        this.equipoRepository = equipoRepository;
    }

    public List<Equipo> obtenerTodosLosEquipos() {
        return equipoRepository.findAll();
    }

    public List<Encuentro> obtenerEncuentrosPorDeporte(Deporte deporte) {
        if (deporte == null) {
            return encuentroRepository.findAll();
        }
        return encuentroRepository.findByDeporte(deporte);
    }

    public void registrarEncuentro(Encuentro encuentro) {
        encuentroRepository.save(encuentro);
    }

    public List<PosicionDTO> obtenerTablaPosiciones(Deporte deporte) {
        List<Encuentro> encuentros = encuentroRepository.findByDeporte(deporte);
        Map<Long, PosicionDTO> tabla = new HashMap<>();

        // Inicializar tabla para todos los equipos de este deporte, aunque no hayan jugado
        for (Equipo equipo : equipoRepository.findByDeporte(deporte)) {
            tabla.put(equipo.getId(), new PosicionDTO(equipo));
        }

        for (Encuentro partido : encuentros) {
            PosicionDTO posLocal = tabla.get(partido.getLocal().getId());
            PosicionDTO posVisitante = tabla.get(partido.getVisitante().getId());

            if(posLocal == null || posVisitante == null) continue;

            posLocal.setPartidosJugados(posLocal.getPartidosJugados() + 1);
            posVisitante.setPartidosJugados(posVisitante.getPartidosJugados() + 1);

            posLocal.setGolesFavor(posLocal.getGolesFavor() + partido.getGolesLocal());
            posLocal.setGolesContra(posLocal.getGolesContra() + partido.getGolesVisitante());
            
            posVisitante.setGolesFavor(posVisitante.getGolesFavor() + partido.getGolesVisitante());
            posVisitante.setGolesContra(posVisitante.getGolesContra() + partido.getGolesLocal());

            if (partido.getGolesLocal() > partido.getGolesVisitante()) {
                // Gana Local
                posLocal.setPartidosGanados(posLocal.getPartidosGanados() + 1);
                posVisitante.setPartidosPerdidos(posVisitante.getPartidosPerdidos() + 1);
                
                posLocal.setPuntos(posLocal.getPuntos() + puntosPorVictoria(deporte));
                posVisitante.setPuntos(posVisitante.getPuntos() + puntosPorDerrota(deporte));

            } else if (partido.getGolesLocal() < partido.getGolesVisitante()) {
                // Gana Visitante
                posVisitante.setPartidosGanados(posVisitante.getPartidosGanados() + 1);
                posLocal.setPartidosPerdidos(posLocal.getPartidosPerdidos() + 1);
                
                posVisitante.setPuntos(posVisitante.getPuntos() + puntosPorVictoria(deporte));
                posLocal.setPuntos(posLocal.getPuntos() + puntosPorDerrota(deporte));

            } else {
                // Empate
                posLocal.setPartidosEmpatados(posLocal.getPartidosEmpatados() + 1);
                posVisitante.setPartidosEmpatados(posVisitante.getPartidosEmpatados() + 1);
                
                posLocal.setPuntos(posLocal.getPuntos() + puntosPorEmpate(deporte));
                posVisitante.setPuntos(posVisitante.getPuntos() + puntosPorEmpate(deporte));
            }
        }

        List<PosicionDTO> listaPosiciones = new ArrayList<>(tabla.values());
        Collections.sort(listaPosiciones);

        return listaPosiciones;
    }

    private int puntosPorVictoria(Deporte deporte) {
        switch (deporte) {
            case FUTBOL: return 3;
            case BASQUET: return 2;
            case VOLEY: return 3; // Asumimos 3 puntos por ganar en voley
            default: return 3;
        }
    }

    private int puntosPorEmpate(Deporte deporte) {
        switch (deporte) {
            case FUTBOL: return 1;
            case BASQUET: return 0; // Normalmente no hay empates
            case VOLEY: return 0; // Normalmente no hay empates
            default: return 1;
        }
    }

    private int puntosPorDerrota(Deporte deporte) {
        switch (deporte) {
            case FUTBOL: return 0;
            case BASQUET: return 1; // FIBA da 1 punto por jugar y perder
            case VOLEY: return 0;
            default: return 0;
        }
    }
}
