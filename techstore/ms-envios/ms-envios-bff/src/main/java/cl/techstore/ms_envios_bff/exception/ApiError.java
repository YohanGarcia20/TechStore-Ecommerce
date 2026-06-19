package cl.techstore.ms_envios_bff.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
public class ApiError {
    private String mensaje;
}