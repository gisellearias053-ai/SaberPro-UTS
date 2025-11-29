package com.uts.saberprouts.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    // Página de inicio
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("titulo", "Sistema Saber Pro UTS");
        model.addAttribute("subtitulo", "Gestión y seguimiento de exámenes Saber Pro y T&T");
        return "index"; // templates/index.html
    }

    // LOGIN COORDINACIÓN (GET)
    @GetMapping("/coordinacion")
    public String loginCoordinacion(
            @RequestParam(name = "error", required = false) String error,
            Model model) {

        model.addAttribute("titulo", "Ingreso Coordinación");
        if (error != null) {
            model.addAttribute("mensajeError", "Usuario o contraseña incorrectos");
        }
        return "coordinacion"; // templates/coordinacion.html
    }

    // LOGIN COORDINACIÓN (POST)
    @PostMapping("/coordinacion/login")
    public String procesarLogin(@RequestParam String usuario,
                                @RequestParam String password) {

        // Credenciales quemadas para el parcial
        if ("admin".equals(usuario) && "1234".equals(password)) {
            return "redirect:/coordinacion/panel";
        }
        return "redirect:/coordinacion?error=true";
    }

    // PANEL COORDINACIÓN
    @GetMapping("/coordinacion/panel")
    public String panelCoordinacion(Model model) {
        model.addAttribute("titulo", "Panel de Coordinación");
        return "coordinacion-panel"; // templates/coordinacion-panel.html
    }

    // Vista para estudiante
    @GetMapping("/estudiante")
    public String estudiante(Model model) {
        model.addAttribute("titulo", "Consulta de resultados - Estudiante");
        return "estudiante"; // templates/estudiante.html
    }
}
