package com.uts.saberprouts.controller;

import com.uts.saberprouts.model.Estudiante;
import com.uts.saberprouts.repository.EstudianteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteRepository estudianteRepository;

    public EstudianteController(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("titulo", "Gestión de Estudiantes");
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        return "estudiantes"; // templates/estudiantes.html
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("titulo", "Nuevo Estudiante");
        model.addAttribute("estudiante", new Estudiante());
        return "estudiante-form"; // templates/estudiante-form.html
    }

    // GUARDAR (crear o editar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("estudiante") Estudiante estudiante) {
        estudianteRepository.save(estudiante);
        return "redirect:/estudiantes";
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Id inválido: " + id));
        model.addAttribute("titulo", "Editar Estudiante");
        model.addAttribute("estudiante", estudiante);
        return "estudiante-form";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        estudianteRepository.deleteById(id);
        return "redirect:/estudiantes";
    }
}

