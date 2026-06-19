package cl.techstore.ms_productos_bff.controller;

import cl.techstore.ms_productos_bff.dto.ProductoDTO;
import cl.techstore.ms_productos_bff.service.ProductoService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(
            ProductoService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<ProductoDTO>>
    listar() {
        return ResponseEntity.ok(
                service.listar()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO>
    buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                service.buscarPorId(id)
        );
    }
    @PostMapping
    public ResponseEntity<ProductoDTO>
    guardar(
            @RequestBody ProductoDTO producto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        service.guardar(producto)
                );
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO>
    actualizar(
            @PathVariable Long id,
            @RequestBody ProductoDTO producto) {
        return ResponseEntity.ok(
                service.actualizar(
                        id,
                        producto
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