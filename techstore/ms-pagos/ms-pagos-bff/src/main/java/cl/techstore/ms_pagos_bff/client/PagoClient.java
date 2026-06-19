package cl.techstore.ms_pagos_bff.client;

import cl.techstore.ms_pagos_bff.dto.PagoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "pagos-bs", url = "http://localhost:8111")
public interface PagoClient {
    @GetMapping("/api/pagos")
    List<PagoDTO> listar();
    @GetMapping("/api/pagos/{id}")
    PagoDTO buscarPorId(
            @PathVariable Long id);
    @PostMapping("/api/pagos")
    PagoDTO guardar(
            @RequestBody PagoDTO pago);
    @PutMapping("/api/pagos/{id}")
    PagoDTO actualizar(
            @PathVariable Long id,
            @RequestBody PagoDTO pago);
    @DeleteMapping("/api/pagos/{id}")
    void eliminar(
            @PathVariable Long id);
}