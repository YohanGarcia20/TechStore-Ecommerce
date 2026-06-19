package cl.techstore.ms_pedidos_bff.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
public class ApiError {
    private String mensaje;
}