package com.uts.saberprouts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uts.saberprouts.model.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    Estudiante findByNumeroDocumento(String numeroDocumento);
}

