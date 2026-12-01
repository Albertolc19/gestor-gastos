package com.gestorgastos.service;

import com.gestorgastos.dto.MovimientoRequestDTO;
import com.gestorgastos.dto.MovimientoResponseDTO;
import com.gestorgastos.dto.ResumenDTO;
import com.gestorgastos.model.Movimiento;
import com.gestorgastos.model.Categoria;
import com.gestorgastos.repository.MovimientoRepository;
import com.gestorgastos.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final CategoriaRepository categoriaRepository;

    public MovimientoService(MovimientoRepository movimientoRepository,
                             CategoriaRepository categoriaRepository) {
        this.movimientoRepository = movimientoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    // Obtener todos los movimientos
    public List<MovimientoResponseDTO> obtenerMovimientos() {

        List<MovimientoResponseDTO> lista = new ArrayList<>();

        for (Movimiento movimiento : movimientoRepository.findAll()) {
            lista.add(mapToResponseDTO(movimiento));
        }

        return lista;
    }

    // Buscar un movimiento por ID
    public MovimientoResponseDTO obtenerMovimiento(Long id) {

        Optional<Movimiento> movimiento = movimientoRepository.findById(id);

        if (movimiento.isPresent()) {
            return mapToResponseDTO(movimiento.get());
        }

        return null;
    }

    // Crear un movimiento
    public MovimientoResponseDTO crearMovimiento(MovimientoRequestDTO dto) {

        if (!validarMovimiento(dto)) {
            return null;
        }

        Optional<Categoria> categoria =
                categoriaRepository.findById(dto.getCategoriaId());

        if (categoria.isPresent()) {

            Movimiento movimiento = mapToEntity(dto);

            movimiento.setCategoria(categoria.get());

            return mapToResponseDTO(movimientoRepository.save(movimiento));
        }

        return null;
    }

    // Modificar un movimiento
    public MovimientoResponseDTO modificarMovimiento(Long id,
                                                     MovimientoRequestDTO dto) {

        if (!validarMovimiento(dto)) {
            return null;
        }

        Optional<Movimiento> movimientoOptional =
                movimientoRepository.findById(id);

        Optional<Categoria> categoriaOptional =
                categoriaRepository.findById(dto.getCategoriaId());

        if (movimientoOptional.isPresent() && categoriaOptional.isPresent()) {

            Movimiento movimiento = movimientoOptional.get();

            movimiento.setConcepto(dto.getConcepto());
            movimiento.setCantidad(dto.getCantidad());
            movimiento.setTipo(dto.getTipo());
            movimiento.setFecha(dto.getFecha());
            movimiento.setCategoria(categoriaOptional.get());

            return mapToResponseDTO(movimientoRepository.save(movimiento));
        }

        return null;
    }

    // Eliminar un movimiento
    public boolean eliminarMovimiento(Long id) {

        if (movimientoRepository.existsById(id)) {

            movimientoRepository.deleteById(id);

            return true;
        }

        return false;
    }

    // Buscar por tipo
    public List<MovimientoResponseDTO> obtenerPorTipo(String tipo) {

        List<MovimientoResponseDTO> lista = new ArrayList<>();

        for (Movimiento movimiento : movimientoRepository.findByTipo(tipo)) {
            lista.add(mapToResponseDTO(movimiento));
        }

        return lista;
    }

    // Buscar por categoría
    public List<MovimientoResponseDTO> obtenerPorCategoria(Long categoriaId) {

        List<MovimientoResponseDTO> lista = new ArrayList<>();

        for (Movimiento movimiento : movimientoRepository.findByCategoriaId(categoriaId)) {
            lista.add(mapToResponseDTO(movimiento));
        }

        return lista;
    }

    // Calcular ingresos
    public double calcularIngresos() {

        double total = 0;

        for (Movimiento movimiento : movimientoRepository.findByTipo("INGRESO")) {
            total += movimiento.getCantidad();
        }

        return total;
    }

    // Calcular gastos
    public double calcularGastos() {

        double total = 0;

        for (Movimiento movimiento : movimientoRepository.findByTipo("GASTO")) {
            total += movimiento.getCantidad();
        }

        return total;
    }

    // Calcular saldo
    public double calcularSaldo() {
        return calcularIngresos() - calcularGastos();
    }

    // Obtener el resumen económico
    public ResumenDTO obtenerResumen() {

        ResumenDTO resumen = new ResumenDTO();

        resumen.setIngresos(calcularIngresos());
        resumen.setGastos(calcularGastos());
        resumen.setSaldo(resumen.getIngresos() - resumen.getGastos());

        return resumen;
    }

    // Validar los datos de un movimiento
    private boolean validarMovimiento(MovimientoRequestDTO dto) {

        if (dto == null) {
            return false;
        }

        if (dto.getConcepto() == null || dto.getConcepto().isBlank()) {
            return false;
        }

        if (!Double.isFinite(dto.getCantidad()) || dto.getCantidad() <= 0) {
            return false;
        }

        if (!"INGRESO".equals(dto.getTipo()) &&
                !"GASTO".equals(dto.getTipo())) {
            return false;
        }

        if (dto.getFecha() == null) {
            return false;
        }

        if (dto.getCategoriaId() == null) {
            return false;
        }

        return true;
    }

    // Convertir una entidad en un ResponseDTO
    private MovimientoResponseDTO mapToResponseDTO(Movimiento movimiento) {

        MovimientoResponseDTO dto = new MovimientoResponseDTO();

        dto.setId(movimiento.getId());
        dto.setConcepto(movimiento.getConcepto());
        dto.setCantidad(movimiento.getCantidad());
        dto.setTipo(movimiento.getTipo());
        dto.setFecha(movimiento.getFecha());

        if (movimiento.getCategoria() != null) {

            dto.setCategoriaId(movimiento.getCategoria().getId());
            dto.setNombreCategoria(movimiento.getCategoria().getNombre());
        }

        return dto;
    }

    // Convertir un RequestDTO en una entidad
    private Movimiento mapToEntity(MovimientoRequestDTO dto) {

        Movimiento movimiento = new Movimiento();

        movimiento.setConcepto(dto.getConcepto());
        movimiento.setCantidad(dto.getCantidad());
        movimiento.setTipo(dto.getTipo());
        movimiento.setFecha(dto.getFecha());

        return movimiento;
    }
}