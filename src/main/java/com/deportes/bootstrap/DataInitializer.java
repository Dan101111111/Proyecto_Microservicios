package com.deportes.bootstrap;

import com.deportes.model.Equipo;
import com.deportes.repository.EquipoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

import com.deportes.model.Deporte;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EquipoRepository equipoRepository;

    public DataInitializer(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (equipoRepository.count() == 0) {
            equipoRepository.saveAll(Arrays.asList(
                    // Fútbol (8)
                    new Equipo("Real Madrid", null, Deporte.FUTBOL),
                    new Equipo("FC Barcelona", null, Deporte.FUTBOL),
                    new Equipo("Manchester City", null, Deporte.FUTBOL),
                    new Equipo("Liverpool", null, Deporte.FUTBOL),
                    new Equipo("Bayern Munich", null, Deporte.FUTBOL),
                    new Equipo("Paris SG", null, Deporte.FUTBOL),
                    new Equipo("Juventus", null, Deporte.FUTBOL),
                    new Equipo("AC Milan", null, Deporte.FUTBOL),

                    // Básquet (8)
                    new Equipo("LA Lakers", null, Deporte.BASQUET),
                    new Equipo("Chicago Bulls", null, Deporte.BASQUET),
                    new Equipo("Golden State Warriors", null, Deporte.BASQUET),
                    new Equipo("Boston Celtics", null, Deporte.BASQUET),
                    new Equipo("Miami Heat", null, Deporte.BASQUET),
                    new Equipo("San Antonio Spurs", null, Deporte.BASQUET),
                    new Equipo("Dallas Mavericks", null, Deporte.BASQUET),
                    new Equipo("Real Madrid Baloncesto", null, Deporte.BASQUET),

                    // Vóley (8)
                    new Equipo("Trentino Volley", null, Deporte.VOLEY),
                    new Equipo("Lube Civitanova", null, Deporte.VOLEY),
                    new Equipo("Zenit Kazan", null, Deporte.VOLEY),
                    new Equipo("Sada Cruzeiro", null, Deporte.VOLEY),
                    new Equipo("Perugia", null, Deporte.VOLEY),
                    new Equipo("UPCN San Juan", null, Deporte.VOLEY),
                    new Equipo("Personal Bolívar", null, Deporte.VOLEY),
                    new Equipo("Selección Nacional", null, Deporte.VOLEY)
            ));
            System.out.println("Equipos cargados exitosamente.");
        }
    }
}
