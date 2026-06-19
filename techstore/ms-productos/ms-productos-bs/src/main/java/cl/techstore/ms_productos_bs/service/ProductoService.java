package cl.techstore.ms_productos_bs.service;

import cl.techstore.ms_productos_bs.client.ProductoClient;
import cl.techstore.ms_productos_bs.dto.ProductoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoClient client;
    public ProductoService(
            ProductoClient client) {
        this.client = client;
    }
    public List<ProductoDTO> listar() {
        return client.listar();
    }
    public ProductoDTO buscarPorId(Long id) {
        return client.buscarPorId(id);
    }
    public ProductoDTO guardar(
            ProductoDTO producto) {

        return client.guardar(producto);
    }
    public ProductoDTO actualizar(
            Long id,
            ProductoDTO producto) {
        return client.actualizar(
                id,
                producto
        );
    }
    public void eliminar(Long id) {
        client.eliminar(id);
    }
}