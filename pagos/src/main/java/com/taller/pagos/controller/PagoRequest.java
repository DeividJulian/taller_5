package com.taller.pagos.controller;

public class PagoRequest {

    private Long id;
    private double monto;
    private Long pedidoId;

    public Long getId() {
        return id;
    }

    public double getMonto() {
        return monto;
    }

    public Long getPedidoId() {
        return pedidoId;
    }
}