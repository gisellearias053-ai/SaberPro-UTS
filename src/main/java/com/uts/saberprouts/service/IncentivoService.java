package com.uts.saberprouts.service;

import com.uts.saberprouts.model.ResultadoPrueba;
import org.springframework.stereotype.Service;

@Service
public class IncentivoService {

    public void aplicarBeneficio(ResultadoPrueba resultado) {
        if (resultado.getPuntajeGlobal() == null || resultado.getTipoPrueba() == null) {
            resultado.setBeneficioDescripcion("Sin información suficiente");
            resultado.setCumpleRequisitoGraduacion(null);
            resultado.setNotaSustitutiva(null);
            resultado.setPorcentajeBeca(null);
            return;
        }

        String tipo = resultado.getTipoPrueba().toUpperCase().trim();
        int puntaje = resultado.getPuntajeGlobal();

        // Regla simple de mínimo para graduarse (ejemplo 80)
        boolean cumpleMinimo = puntaje >= 80;
        resultado.setCumpleRequisitoGraduacion(cumpleMinimo);

        // Valores de ejemplo, puedes ajustarlos a lo que te pida la UTS
        if (tipo.contains("T&T")) {
            // Supongamos rangos para Saber T&T (0–200)
            if (puntaje >= 171) {
                resultado.setBeneficioDescripcion("Beca 100% derechos de grado + exoneración trabajo de grado");
                resultado.setNotaSustitutiva(5.0);
                resultado.setPorcentajeBeca(100);
            } else if (puntaje >= 151) {
                resultado.setBeneficioDescripcion("Beca 50% derechos de grado + exoneración trabajo de grado");
                resultado.setNotaSustitutiva(4.7);
                resultado.setPorcentajeBeca(50);
            } else if (puntaje >= 120) {
                resultado.setBeneficioDescripcion("Exoneración de seminario/trabajo de grado (sin beca)");
                resultado.setNotaSustitutiva(4.5);
                resultado.setPorcentajeBeca(0);
            } else if (cumpleMinimo) {
                resultado.setBeneficioDescripcion("Cumple requisito mínimo, sin incentivos adicionales");
                resultado.setNotaSustitutiva(null);
                resultado.setPorcentajeBeca(0);
            } else {
                resultado.setBeneficioDescripcion("No cumple requisito mínimo para graduarse");
                resultado.setNotaSustitutiva(null);
                resultado.setPorcentajeBeca(0);
            }

        } else { // Tratamos como Saber Pro (0–300)
            if (puntaje >= 241) {
                resultado.setBeneficioDescripcion("Beca 100% derechos de grado + exoneración trabajo de grado");
                resultado.setNotaSustitutiva(5.0);
                resultado.setPorcentajeBeca(100);
            } else if (puntaje >= 211) {
                resultado.setBeneficioDescripcion("Beca 50% derechos de grado + exoneración trabajo de grado");
                resultado.setNotaSustitutiva(4.7);
                resultado.setPorcentajeBeca(50);
            } else if (puntaje >= 180) {
                resultado.setBeneficioDescripcion("Exoneración de seminario/trabajo de grado (sin beca)");
                resultado.setNotaSustitutiva(4.5);
                resultado.setPorcentajeBeca(0);
            } else if (cumpleMinimo) {
                resultado.setBeneficioDescripcion("Cumple requisito mínimo, sin incentivos adicionales");
                resultado.setNotaSustitutiva(null);
                resultado.setPorcentajeBeca(0);
            } else {
                resultado.setBeneficioDescripcion("No cumple requisito mínimo para graduarse");
                resultado.setNotaSustitutiva(null);
                resultado.setPorcentajeBeca(0);
            }
        }
    }
}

