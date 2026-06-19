package cl.techstore.ms_pedidos_bff.client;

import cl.techstore.ms_pedidos_bff.dto.PedidoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "ms-pedidos-db", url = "http://localhost:8101")
public interface PedidoClient {
    @GetMapping("/api/pedidos")
    List<PedidoDTO> listar();
    @GetMapping("/api/pedidos/{id}")
    PedidoDTO buscarPorId(
            @PathVariable Long id);
    @PostMapping("/api/pedidos")
    PedidoDTO guardar(
            @RequestBody PedidoDTO pedido);
    @PutMapping("/api/pedidos/{id}")
    PedidoDTO actualizar(
            @PathVariable Long id,
            @RequestBody PedidoDTO pedido);
    @DeleteMapping("/api/pedidos/{id}")
    void eliminar(
            @PathVariable Long id);
}