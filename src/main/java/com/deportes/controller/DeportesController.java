package com.deportes.controller;

import com.deportes.model.Deporte;
import com.deportes.model.Encuentro;
import com.deportes.service.DeportesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class DeportesController {

    private final DeportesService deportesService;

    public DeportesController(DeportesService deportesService) {
        this.deportesService = deportesService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("equipos", deportesService.obtenerTodosLosEquipos());
        model.addAttribute("deportes", Deporte.values());
        
        Encuentro encuentro = new Encuentro();
        encuentro.setFecha(LocalDate.now());
        model.addAttribute("encuentro", encuentro);
        
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarEncuentro(@ModelAttribute Encuentro encuentro, RedirectAttributes redirectAttributes) {
        try {
            if(encuentro.getLocal().getId().equals(encuentro.getVisitante().getId())) {
                // No se puede jugar contra sí mismo
                redirectAttributes.addFlashAttribute("mensajeError", "Error al registrar el encuentro.");
                return "redirect:/registro";
            }
            deportesService.registrarEncuentro(encuentro);
            redirectAttributes.addFlashAttribute("mensajeExito", "¡Encuentro registrado correctamente!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "Error al registrar el encuentro.");
        }
        return "redirect:/registro";
    }

    @GetMapping("/posiciones")
    public String mostrarPosiciones(@RequestParam(name = "deporte", defaultValue = "FUTBOL") Deporte deporte, Model model) {
        model.addAttribute("posiciones", deportesService.obtenerTablaPosiciones(deporte));
        model.addAttribute("deportes", Deporte.values());
        model.addAttribute("deporteSeleccionado", deporte);
        return "posiciones";
    }

    @GetMapping("/encuentros")
    public String mostrarEncuentros(@RequestParam(name = "deporte", required = false) Deporte deporte, Model model) {
        model.addAttribute("encuentros", deportesService.obtenerEncuentrosPorDeporte(deporte));
        model.addAttribute("deportes", Deporte.values());
        model.addAttribute("deporteSeleccionado", deporte);
        return "encuentros";
    }
}
