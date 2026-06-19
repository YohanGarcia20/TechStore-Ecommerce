package cl.techstore.ms_pedidos_bff.controller;

import cl.techstore.ms_pedidos_bff.dto.PedidoDTO;
import cl.techstore.ms_pedidos_bff.service.PedidoService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class PedidoController {
    private final PedidoService service;
    public PedidoController(
            PedidoService service) {

        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<PedidoDTO>>
    listar() {
        return ResponseEntity.ok(
                service.listar()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO>
    buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                service.buscarPorId(id)
        );
    }
    @PostMapping
    public ResponseEntity<PedidoDTO>
    guardar(
            @RequestBody PedidoDTO pedido) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        service.guardar(pedido)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<PedidoDTO>
    actualizar(
            @PathVariable Long id,
            @RequestBody PedidoDTO pedido) {
        return ResponseEntity.ok(
                service.actualizar(
                        id,
                        pedido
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