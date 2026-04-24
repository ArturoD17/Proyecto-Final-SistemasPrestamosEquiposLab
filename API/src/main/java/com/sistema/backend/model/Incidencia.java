package com.sistema.backend.model;

import jakarta.validation.constraints.NotBlank;

public class Incidencia {

    private String id;

    @NotBlank(message = "El equipo es obligatorio")
    private String equipo;

    @NotBlank(message = "El estudiante es obligatorio")
    private String estudiante;

    @NotBlank(message = "La matrícula es obligatoria")
    private String matricula;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    private String gravedad; // info, baja, media, alta
    private String fecha;

    // =========================
    // CONSTRUCTOR VACÍO (Firebase)
    // =========================
    public Incidencia() {}

    // =========================
    // CONSTRUCTOR OPCIONAL
    // =========================
    public Incidencia(String id, String equipo, String estudiante,
                      String matricula, String descripcion,
                      String gravedad, String fecha) {
        this.id = id;
        this.equipo = equipo;
        this.estudiante = estudiante;
        this.matricula = matricula;
        this.descripcion = descripcion;
        this.gravedad = gravedad;
        this.fecha = fecha;
    }

    // =========================
    // GETTERS Y SETTERS
    // =========================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(String estudiante) {
        this.estudiante = estudiante;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(String gravedad) {
        this.gravedad = gravedad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    // =========================
    // DEBUG
    // =========================
    @Override
    public String toString() {
        return "Incidencia{" +
                "id='" + id + '\'' +
                ", equipo='" + equipo + '\'' +
                ", estudiante='" + estudiante + '\'' +
                ", matricula='" + matricula + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", gravedad='" + gravedad + '\'' +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}