package com.uts.saberprouts.controller;

import com.uts.saberprouts.model.Estudiante;
import com.uts.saberprouts.model.ResultadoPrueba;
import com.uts.saberprouts.repository.EstudianteRepository;
import com.uts.saberprouts.repository.ResultadoPruebaRepository;
import com.uts.saberprouts.service.IncentivoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/resultados")
public class ResultadoPruebaController {

    private final ResultadoPruebaRepository resultadoRepository;
    private final EstudianteRepository estudianteRepository;
    private final IncentivoService incentivoService;

    public ResultadoPruebaController(ResultadoPruebaRepository resultadoRepository,
                                     EstudianteRepository estudianteRepository,
                                     IncentivoService incentivoService) {
        this.resultadoRepository = resultadoRepository;
        this.estudianteRepository = estudianteRepository;
        this.incentivoService = incentivoService;
    }

    // LISTA GENERAL
    @GetMapping
    public String listar(Model model) {
        List<ResultadoPrueba> resultados = resultadoRepository.findAll();
        model.addAttribute("titulo", "Resultados de Pruebas");
        model.addAttribute("resultados", resultados);
        return "resultados"; // templates/resultados.html
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("titulo", "Registrar Resultado de Prueba");
        model.addAttribute("resultado", new ResultadoPrueba());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        return "resultado-form"; // templates/resultado-form.html
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("resultado") ResultadoPrueba resultado,
                          @RequestParam("estudianteId") Long estudianteId) {

        Estudiante est = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
        resultado.setEstudiante(est);

        // Aplicar reglas de beneficio
        incentivoService.aplicarBeneficio(resultado);

        resultadoRepository.save(resultado);
        return "redirect:/resultados";
    }

    // (Opcional) ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        resultadoRepository.deleteById(id);
        return "redirect:/resultados";
    }
}
