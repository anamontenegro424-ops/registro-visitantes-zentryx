package com.zentryx;

import java.time.LocalDateTime;

public class Visitante {

    private String nombre;
    private String documento;
    private String apellido;
private String telefono;
    private LocalDateTime fechaHoraIngreso;
    private boolean autorizado;

public Visitante(String nombre, String apellido, String documento, String telefono) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.documento = documento;
    this.telefono = telefono;
    this.autorizado = false;
    this.fechaHoraIngreso = LocalDateTime.now();
}

public boolean verificarAutorizacion() {
    return autorizado;
}

public void autorizar() {
    this.autorizado = true;
}
public String mostrarDatos() {
    return "Nombre: " + nombre
            + " | Apellido: " + apellido
            + " | Documento: " + documento
            + " | Telefono: " + telefono
            + " | Fecha y hora: " + fechaHoraIngreso;
}
public String getNombre() {
    return nombre;
}

public String getApellido() {
    return apellido;
}

public String getDocumento() {
    return documento;
}

public String getTelefono() {
    return telefono;
}
}