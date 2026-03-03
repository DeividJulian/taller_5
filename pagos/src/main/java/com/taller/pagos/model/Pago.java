package com.taller.pagos.model;

import java.time.LocalDateTime;

public class Pago {

    private Long id;
    private double monto;
    private LocalDateTime fecha;
    private String estado;
    private Long pedidoId;

    public Pago(Long id, double monto, Long pedidoId) {
        validarMonto(monto);
        this.id = id;
        this.monto = monto;
        this.pedidoId = pedidoId;
        this.fecha = LocalDateTime.now();
        this.estado = "PENDIENTE";
    }

    public Long getId() {
        return id;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public void procesarPago() {
        if (!"PENDIENTE".equals(this.estado)) {
            throw new IllegalStateException("El pago ya fue procesado.");
        }
        this.estado = "PROCESADO";
    }

    private void validarMonto(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
    }
}