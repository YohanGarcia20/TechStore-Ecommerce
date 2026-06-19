package cl.techstore.ms_envios_bff.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnvioDTO {
    private Long id;
    private Long pedidoId;
    private String direccion;
    private String empresaTransporte;
    private String estado;
    private String fechaEnvio;
}