package com.example.backend.models;

import java.time.LocalDateTime;

public class Usuario {
    private Long id;
    private String clave;
    private String tipo;
    private String nombre;
    private String username;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String password;
    private String tipoUsuario;
    private LocalDateTime fechaInicioSesion;
    private LocalDateTime fechaFinSesion;
    private String tiempoEnLinea;
    private String estatus;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public LocalDateTime getFechaInicioSesion() {
        return fechaInicioSesion;
    }

    public void setFechaInicioSesion(LocalDateTime fechaInicioSesion) {
        this.fechaInicioSesion = fechaInicioSesion;
    }

    public LocalDateTime getFechaFinSesion() {
        return fechaFinSesion;
    }

    public void setFechaFinSesion(LocalDateTime fechaFinSesion) {
        this.fechaFinSesion = fechaFinSesion;
    }

    public String getTiempoEnLinea() {
        return tiempoEnLinea;
    }

    public void setTiempoEnLinea(String tiempoEnLinea) {
        this.tiempoEnLinea = tiempoEnLinea;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }
}