package com.gestorgastos.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MovimientoResponseDTO {

    private Long id;
    private String concepto;
    private double cantidad;
    private String tipo;
    private LocalDate fecha;
    private Long categoriaId;
    private String nombreCategoria;
}