package cl.techstore.ms_productos_bff.service;

import cl.techstore.ms_productos_bff.client.ProductoClient;
import cl.techstore.ms_productos_bff.dto.ProductoDTO;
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