package com.taller.pagos.service;

import com.taller.pagos.model.Pago;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PagoService {

    private List<Pago> pagos = new ArrayList<>();

    public void registrarPago(Pago pago) {
        pago.procesarPago();
        pagos.add(pago);
    }

    public List<Pago> listarPagos() {
        return new ArrayList<>(pagos);
    }

    Pago buscarPorId(Long id) {
        return pagos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}