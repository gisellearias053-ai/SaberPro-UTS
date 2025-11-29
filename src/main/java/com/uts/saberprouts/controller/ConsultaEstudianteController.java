package com.uts.saberprouts.controller;

import com.uts.saberprouts.model.Estudiante;
import com.uts.saberprouts.model.ResultadoPrueba;
import com.uts.saberprouts.repository.EstudianteRepository;
import com.uts.saberprouts.repository.ResultadoPruebaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ConsultaEstudianteController {

    private final EstudianteRepository estudianteRepository;
    private final ResultadoPruebaRepository resultadoPruebaRepository;

    public ConsultaEstudianteController(EstudianteRepository estudianteRepository,
                                        ResultadoPruebaRepository resultadoPruebaRepository) {
        this.estudianteRepository = estudianteRepository;
        this.resultadoPruebaRepository = resultadoPruebaRepository;
    }

    @PostMapping("/consulta-estudiante")
    public String consultarPorDocumento(@RequestParam("documento") String documento,
                                        Model model) {

        model.addAttribute("titulo", "Consulta de resultados - Estudiante");

        String doc = (documento != null) ? documento.trim() : "";
        model.addAttribute("documentoBuscado", doc);   // para rellenar el input

        if (doc.isEmpty()) {
            model.addAttribute("mensajeError", "Debes ingresar tu número de documento.");
            return "estudiante";
        }

        Estudiante estudiante = estudianteRepository.findByNumeroDocumento(doc);

        if (estudiante == null) {
            model.addAttribute("mensajeError",
                    "No se encontraron registros para el documento: " + doc);
            return "estudiante";
        }

        List<ResultadoPrueba> resultados =
                resultadoPruebaRepository.findByEstudianteOrderByFechaPresentacionDesc(estudiante);

        if (resultados.isEmpty()) {
            model.addAttribute("mensajeInfo",
                    "El estudiante " + estudiante.getNombres() + " " + estudiante.getApellidos()
                            + " no tiene resultados registrados aún.");
        }

        model.addAttribute("estudianteEncontrado", estudiante);
        model.addAttribute("resultados", resultados);

        return "estudiante";
    }
}
