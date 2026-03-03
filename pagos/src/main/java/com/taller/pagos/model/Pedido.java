package com.taller.pagos.model;

import java.util.Date;

public class Pedido {

    private Long id;
    private Date fecha;
    private String estado;
    private double total;

    // ✅ Constructor
    public Pedido(Long id, Date fecha, String estado, double total) {
        this.id = id;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
    }

    // ✅ Getters
    public Long getId() {
        return id;
    }

    public Date getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public double getTotal() {
        return total;
    }

    // ❗ SIN setter público para estado (esto te lo preguntan en el análisis)

    // ✅ Métodos de negocio
    public void confirmar() {
        this.estado = "CONFIRMADO";
    }

    public void cancelar() {
        this.estado = "CANCELADO";
    }

    public void calcularTotal(double totalCalculado) {
        this.total = totalCalculado;
    }
}