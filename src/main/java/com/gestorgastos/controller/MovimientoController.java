package com.gestorgastos.controller;

import com.gestorgastos.dto.MovimientoRequestDTO;
import com.gestorgastos.dto.MovimientoResponseDTO;
import com.gestorgastos.dto.ResumenDTO;
import com.gestorgastos.service.MovimientoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    // Obtener todos los movimientos
    @GetMapping
    public List<MovimientoResponseDTO> obtenerMovimientos() {
        return movimientoService.obtenerMovimientos();
    }

    // Obtener un movimiento por ID
    @GetMapping("/{id}")
    public MovimientoResponseDTO obtenerMovimiento(@PathVariable Long id) {
        return movimientoService.obtenerMovimiento(id);
    }

    // Crear un movimiento
    @PostMapping
    public String crearMovimiento(@RequestBody MovimientoRequestDTO dto) {

        MovimientoResponseDTO movimiento =
                movimientoService.crearMovimiento(dto);

        if (movimiento != null) {
            return "Movimiento creado correctamente";
        }

        return "Datos incorrectos o categoria no encontrada";
    }

    // Modificar un movimiento
    @PutMapping("/{id}")
    public String modificarMovimiento(
            @PathVariable Long id,
            @RequestBody MovimientoRequestDTO dto) {

        if (movimientoService.obtenerMovimiento(id) == null) {
            return "Movimiento no encontrado";
        }

        MovimientoResponseDTO movimiento =
                movimientoService.modificarMovimiento(id, dto);

        if (movimiento != null) {
            return "Movimiento modificado correctamente";
        }

        return "Datos incorrectos o categoria no encontrada";
    }

    // Eliminar un movimiento
    @DeleteMapping("/{id}")
    public String eliminarMovimiento(@PathVariable Long id) {

        if (movimientoService.eliminarMovimiento(id)) {
            return "Movimiento eliminado correctamente";
        }

        return "Movimiento no encontrado";
    }

    // Filtrar por tipo
    @GetMapping("/tipo/{tipo}")
    public List<MovimientoResponseDTO> obtenerPorTipo(
            @PathVariable String tipo) {

        return movimientoService.obtenerPorTipo(tipo);
    }

    // Filtrar por categoría
    @GetMapping("/categoria/{id}")
    public List<MovimientoResponseDTO> obtenerPorCategoria(
            @PathVariable Long id) {

        return movimientoService.obtenerPorCategoria(id);
    }

    // Obtener resumen económico
    @GetMapping("/resumen")
    public ResumenDTO obtenerResumen() {
        return movimientoService.obtenerResumen();
    }
}