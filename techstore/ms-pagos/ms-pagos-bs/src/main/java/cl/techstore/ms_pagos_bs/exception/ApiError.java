package cl.techstore.ms_pagos_bs.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
public class ApiError {
    private String mensaje;
}