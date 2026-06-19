package cl.techstore.ms_pedidos_bs.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
    private Long id;
    private Long usuarioId;
    private String fechaPedido;
    private Double total;
    private String estado;
}