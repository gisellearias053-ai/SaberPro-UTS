package com.uts.saberprouts.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "resultados_prueba")
public class ResultadoPrueba {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Saber Pro o Saber T&T
    @Column(nullable = false, length = 20)
    private String tipoPrueba;

    @Column(nullable = false)
    private LocalDate fechaPresentacion;

    @Column(length = 30)
    private String numeroRegistroIcfes;

    @Column(nullable = false)
    private Integer puntajeGlobal;

    // Algunas competencias (puedes ampliar si quieres)
    private Integer lecturaCritica;
    private Integer razonamientoCuantitativo;
    private Integer comunicacionEscrita;
    private Integer competenciasCiudadanas;
    private Integer ingles;

    // Relación con Estudiante
    @ManyToOne(optional = false)
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    // Campos de beneficio calculado
    @Column(length = 100)
    private String beneficioDescripcion;

    private Double notaSustitutiva;      // 4.5, 4.7, 5.0, etc.
    private Integer porcentajeBeca;      // 0, 50, 100
    private Boolean cumpleRequisitoGraduacion;

    public ResultadoPrueba() {
    }

    // ===== Getters y Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipoPrueba() {
        return tipoPrueba;
    }

    public void setTipoPrueba(String tipoPrueba) {
        this.tipoPrueba = tipoPrueba;
    }

    public LocalDate getFechaPresentacion() {
        return fechaPresentacion;
    }

    public void setFechaPresentacion(LocalDate fechaPresentacion) {
        this.fechaPresentacion = fechaPresentacion;
    }

    public String getNumeroRegistroIcfes() {
        return numeroRegistroIcfes;
    }

    public void setNumeroRegistroIcfes(String numeroRegistroIcfes) {
        this.numeroRegistroIcfes = numeroRegistroIcfes;
    }

    public Integer getPuntajeGlobal() {
        return puntajeGlobal;
    }

    public void setPuntajeGlobal(Integer puntajeGlobal) {
        this.puntajeGlobal = puntajeGlobal;
    }

    public Integer getLecturaCritica() {
        return lecturaCritica;
    }

    public void setLecturaCritica(Integer lecturaCritica) {
        this.lecturaCritica = lecturaCritica;
    }

    public Integer getRazonamientoCuantitativo() {
        return razonamientoCuantitativo;
    }

    public void setRazonamientoCuantitativo(Integer razonamientoCuantitativo) {
        this.razonamientoCuantitativo = razonamientoCuantitativo;
    }

    public Integer getComunicacionEscrita() {
        return comunicacionEscrita;
    }

    public void setComunicacionEscrita(Integer comunicacionEscrita) {
        this.comunicacionEscrita = comunicacionEscrita;
    }

    public Integer getCompetenciasCiudadanas() {
        return competenciasCiudadanas;
    }

    public void setCompetenciasCiudadanas(Integer competenciasCiudadanas) {
        this.competenciasCiudadanas = competenciasCiudadanas;
    }

    public Integer getIngles() {
        return ingles;
    }

    public void setIngles(Integer ingles) {
        this.ingles = ingles;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public String getBeneficioDescripcion() {
        return beneficioDescripcion;
    }

    public void setBeneficioDescripcion(String beneficioDescripcion) {
        this.beneficioDescripcion = beneficioDescripcion;
    }

    public Double getNotaSustitutiva() {
        return notaSustitutiva;
    }

    public void setNotaSustitutiva(Double notaSustitutiva) {
        this.notaSustitutiva = notaSustitutiva;
    }

    public Integer getPorcentajeBeca() {
        return porcentajeBeca;
    }

    public void setPorcentajeBeca(Integer porcentajeBeca) {
        this.porcentajeBeca = porcentajeBeca;
    }

    public Boolean getCumpleRequisitoGraduacion() {
        return cumpleRequisitoGraduacion;
    }

    public void setCumpleRequisitoGraduacion(Boolean cumpleRequisitoGraduacion) {
        this.cumpleRequisitoGraduacion = cumpleRequisitoGraduacion;
    }
}
