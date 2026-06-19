package cl.techstore.ms_pagos_bs.service;

import cl.techstore.ms_pagos_bs.client.PagoClient;
import cl.techstore.ms_pagos_bs.dto.PagoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {
    private final PagoClient client;
    public PagoService(
            PagoClient client) {
        this.client = client;
    }
    public List<PagoDTO> listar() {
        return client.listar();
    }
    public PagoDTO buscarPorId(Long id) {
        return client.buscarPorId(id);
    }
    public PagoDTO guardar(
            PagoDTO pago) {
        if (pago.getMonto() <= 0) {
            throw new RuntimeException(
                    "El monto debe ser mayor a cero"
            );
        }
        return client.guardar(pago);
    }
    public PagoDTO actualizar(
            Long id,
            PagoDTO pago) {
        if (pago.getMonto() <= 0) {
            throw new RuntimeException(
                    "El monto debe ser mayor a cero"
            );
        }
        return client.actualizar(
                id,
                pago
        );
    }
    public void eliminar(Long id) {
        client.eliminar(id);
    }
}