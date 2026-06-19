package cl.techstore.ms_envios_bff.client;

import cl.techstore.ms_envios_bff.dto.EnvioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "ms-envios-bs", url = "http://localhost:8121")
public interface EnvioClient {
    @GetMapping("/api/envios")
    List<EnvioDTO> listar();
    @GetMapping("/api/envios/{id}")
    EnvioDTO buscarPorId(
            @PathVariable Long id);
    @PostMapping("/api/envios")
    EnvioDTO guardar(
            @RequestBody EnvioDTO envio);
    @PutMapping("/api/envios/{id}")
    EnvioDTO actualizar(
            @PathVariable Long id,
            @RequestBody EnvioDTO envio);
    @DeleteMapping("/api/envios/{id}")
    void eliminar(
            @PathVariable Long id);
}