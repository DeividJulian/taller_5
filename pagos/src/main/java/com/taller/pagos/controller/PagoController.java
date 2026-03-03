package com.taller.pagos.controller;

import com.taller.pagos.model.Pago;
import com.taller.pagos.service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @PostMapping
    public String registrarPago(@RequestBody PagoRequest request) {

        Pago pago = new Pago(
                request.getId(),
                request.getMonto(),
                request.getPedidoId()
        );

        pagoService.registrarPago(pago);
        return "Pago registrado correctamente";
    }

    @GetMapping
    public List<Pago> listarPagos() {
        return pagoService.listarPagos();
    }
}