package cl.techstore.ms_pagos_bff.controller;

import cl.techstore.ms_pagos_bff.dto.PagoDTO;
import cl.techstore.ms_pagos_bff.service.PagoService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {
    private final PagoService service;
    public PagoController(
            PagoService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<PagoDTO>>
    listar() {
        return ResponseEntity.ok(
                service.listar()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<PagoDTO>
    buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                service.buscarPorId(id)
        );
    }
    @PostMapping
    public ResponseEntity<PagoDTO>
    guardar(
            @RequestBody PagoDTO pago) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        service.guardar(pago)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<PagoDTO>
    actualizar(
            @PathVariable Long id,
            @RequestBody PagoDTO pago) {
        return ResponseEntity.ok(
                service.actualizar(
                        id,
                        pago
                )
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}