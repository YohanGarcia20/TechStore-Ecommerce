package cl.techstore.ms_pagos_bff.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagoDTO {

    private Long id;
    private Long pedidoId;
    private Double monto;
    private String metodoPago;
    private String estadoPago;
    private String fechaPago;
}