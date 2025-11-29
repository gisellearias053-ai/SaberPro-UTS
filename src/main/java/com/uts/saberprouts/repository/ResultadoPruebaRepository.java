package com.uts.saberprouts.repository;

import com.uts.saberprouts.model.ResultadoPrueba;
import com.uts.saberprouts.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultadoPruebaRepository extends JpaRepository<ResultadoPrueba, Long> {

    List<ResultadoPrueba> findByEstudiante(Estudiante estudiante);

    List<ResultadoPrueba> findByEstudianteOrderByFechaPresentacionDesc(Estudiante estudiante);
}
