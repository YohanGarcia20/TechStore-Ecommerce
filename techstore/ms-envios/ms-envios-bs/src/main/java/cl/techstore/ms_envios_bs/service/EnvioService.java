package cl.techstore.ms_envios_bs.service;

import cl.techstore.ms_envios_bs.client.EnvioClient;
import cl.techstore.ms_envios_bs.dto.EnvioDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnvioService {
    private final EnvioClient client;
    public EnvioService(
            EnvioClient client) {
        this.client = client;
    }
    public List<EnvioDTO> listar() {
        return client.listar();
    }
    public EnvioDTO buscarPorId(Long id) {
        return client.buscarPorId(id);
    }
    public EnvioDTO guardar(
            EnvioDTO envio) {
        if (envio.getDireccion() == null ||
                envio.getDireccion().isBlank()) {
            throw new RuntimeException(
                    "La dirección es obligatoria"
            );
        }
        return client.guardar(envio);
    }
    public EnvioDTO actualizar(
            Long id,
            EnvioDTO envio) {
        if (envio.getDireccion() == null ||
                envio.getDireccion().isBlank()) {
            throw new RuntimeException(
                    "La dirección es obligatoria"
            );
        }
        return client.actualizar(
                id,
                envio
        );
    }
    public void eliminar(Long id) {
        client.eliminar(id);
    }
}