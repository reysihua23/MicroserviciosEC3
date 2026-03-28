package com.example.ms_estadisticas.model;

import java.util.Date;

public class Estadisticas {
    private String usuario;
    private long totalTareas;
    private long tareasCompletadas;
    private long tareasPendientes;
    private double porcentajeCompletado;
    private Date fechaConsulta;

    public Estadisticas() {}

    public Estadisticas(String usuario, long totalTareas, long tareasCompletadas,
                        long tareasPendientes, double porcentajeCompletado, Date fechaConsulta) {
        this.usuario = usuario;
        this.totalTareas = totalTareas;
        this.tareasCompletadas = tareasCompletadas;
        this.tareasPendientes = tareasPendientes;
        this.porcentajeCompletado = porcentajeCompletado;
        this.fechaConsulta = fechaConsulta;
    }

    // Getters y Setters
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public long getTotalTareas() { return totalTareas; }
    public void setTotalTareas(long totalTareas) { this.totalTareas = totalTareas; }

    public long getTareasCompletadas() { return tareasCompletadas; }
    public void setTareasCompletadas(long tareasCompletadas) { this.tareasCompletadas = tareasCompletadas; }

    public long getTareasPendientes() { return tareasPendientes; }
    public void setTareasPendientes(long tareasPendientes) { this.tareasPendientes = tareasPendientes; }

    public double getPorcentajeCompletado() { return porcentajeCompletado; }
    public void setPorcentajeCompletado(double porcentajeCompletado) { this.porcentajeCompletado = porcentajeCompletado; }

    public Date getFechaConsulta() { return fechaConsulta; }
    public void setFechaConsulta(Date fechaConsulta) { this.fechaConsulta = fechaConsulta; }
}