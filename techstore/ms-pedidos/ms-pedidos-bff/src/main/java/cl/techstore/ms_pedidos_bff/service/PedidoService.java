package cl.techstore.ms_pedidos_bff.service;

import cl.techstore.ms_pedidos_bff.client.PedidoClient;
import cl.techstore.ms_pedidos_bff.dto.PedidoDTO;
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
        return client.guardar(pedido);
    }
    public PedidoDTO actualizar(
            Long id,
            PedidoDTO pedido) {
        return client.actualizar(
                id,
                pedido
        );
    }
    public void eliminar(Long id) {
        client.eliminar(id);
    }
}