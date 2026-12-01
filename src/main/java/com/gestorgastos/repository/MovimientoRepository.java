package com.gestorgastos.repository;

import com.gestorgastos.model.Movimiento;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimientoRepository extends CrudRepository<Movimiento, Long> {

    List<Movimiento> findAll();

    List<Movimiento> findByTipo(String tipo);

    List<Movimiento> findByCategoriaId(Long categoriaId);
}