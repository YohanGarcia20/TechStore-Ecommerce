package cl.techstore.ms_envios_bff.service;

import cl.techstore.ms_envios_bff.client.EnvioClient;
import cl.techstore.ms_envios_bff.dto.EnvioDTO;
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
        return client.guardar(envio);
    }
    public EnvioDTO actualizar(
            Long id,
            EnvioDTO envio) {
        return client.actualizar(
                id,
                envio
        );
    }
    public void eliminar(Long id) {
        client.eliminar(id);
    }
}