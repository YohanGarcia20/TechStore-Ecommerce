package cl.techstore.ms_productos_bff.client;

import cl.techstore.ms_productos_bff.dto.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "ms-productos-bs", url = "http://localhost:8090")
public interface ProductoClient {
    @GetMapping("/api/productos")
    List<ProductoDTO> listar();
    @GetMapping("/api/productos/{id}")
    ProductoDTO buscarPorId(
            @PathVariable Long id);
    @PostMapping("/api/productos")
    ProductoDTO guardar(
            @RequestBody ProductoDTO producto);
    @PutMapping("/api/productos/{id}")
    ProductoDTO actualizar(
            @PathVariable Long id,
            @RequestBody ProductoDTO producto);
    @DeleteMapping("/api/productos/{id}")
    void eliminar(
            @PathVariable Long id);
}