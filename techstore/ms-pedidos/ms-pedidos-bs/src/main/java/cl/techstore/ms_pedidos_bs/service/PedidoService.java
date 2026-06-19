package cl.techstore.ms_pedidos_bs.service;

import cl.techstore.ms_pedidos_bs.client.PedidoClient;
import cl.techstore.ms_pedidos_bs.dto.PedidoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoClient client;
    public PedidoService(
            PedidoClient client) {
        this.client = client;
    }
    public List<PedidoDTO> listar() {
        return client.listar();
    }
    public PedidoDTO buscarPorId(Long id) {
        return client.buscarPorId(id);
    }
    public PedidoDTO guardar(
            PedidoDTO pedido) {
        if (pedido.getTotal() <= 0) {
            throw new RuntimeException(
                    "El total del pedido debe ser mayor a cero"
            );
        }
        return client.guardar(pedido);
    }
    public PedidoDTO actualizar(
            Long id,
            PedidoDTO pedido) {
        if (pedido.getTotal() <= 0) {
            throw new RuntimeException(
                    "El total del pedido debe ser mayor a cero"
            );
        }
        return client.actualizar(
                id,
                pedido
        );
    }
    public void eliminar(Long id) {
        client.eliminar(id);
    }
}