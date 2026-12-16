package com.portafolio.finanzas_backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity // Le dice a Spring que esta clase será una tabla en la base de datos
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;
    private Double monto;
    private String tipo; // "INGRESO" o "GASTO"
    private String categoria;
    private LocalDate fecha;

    // Constructor vacío obligatorio para JPA
    public Transaccion() {}

    // Getters y Setters (En VS Code puedes hacer clic derecho -> Source Action -> Generate Getters and Setters)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}