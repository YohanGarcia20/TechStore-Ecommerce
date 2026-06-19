package cl.techstore.ms_envios_bff.controller;

import cl.techstore.ms_envios_bff.dto.EnvioDTO;
import cl.techstore.ms_envios_bff.service.EnvioService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/envios")
public class EnvioController {
    private final EnvioService service;
    public EnvioController(
            EnvioService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<EnvioDTO>>
    listar() {
        return ResponseEntity.ok(
                service.listar()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<EnvioDTO>
    buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                service.buscarPorId(id)
        );
    }
    @PostMapping
    public ResponseEntity<EnvioDTO>
    guardar(
            @RequestBody EnvioDTO envio) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        service.guardar(envio)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<EnvioDTO>
    actualizar(
            @PathVariable Long id,
            @RequestBody EnvioDTO envio) {
        return ResponseEntity.ok(
                service.actualizar(
                        id,
                        envio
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