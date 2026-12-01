package com.gestorgastos.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MovimientoRequestDTO {

    private String concepto;
    private double cantidad;
    private String tipo;
    private LocalDate fecha;
    private Long categoriaId;
}