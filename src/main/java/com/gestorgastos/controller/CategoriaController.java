package com.gestorgastos.controller;

import com.gestorgastos.model.Categoria;
import com.gestorgastos.service.CategoriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // Obtener todas las categorías
    @GetMapping
    public List<Categoria> obtenerCategorias() {
        return categoriaService.obtenerCategorias();
    }

    // Obtener una categoría por ID
    @GetMapping("/{id}")
    public Categoria obtenerCategoria(@PathVariable Long id) {

        Optional<Categoria> categoria = categoriaService.obtenerCategoria(id);

        if (categoria.isPresent()) {
            return categoria.get();
        }

        return null;
    }

    // Crear una categoría
    @PostMapping
    public String crearCategoria(@RequestBody Categoria categoria) {

        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            return "El nombre es obligatorio";
        }

        categoria.setId(null);
        categoriaService.crearCategoria(categoria);

        return "Categoria creada correctamente";
    }

    // Modificar una categoría
    @PutMapping("/{id}")
    public String modificarCategoria(
            @PathVariable Long id,
            @RequestBody Categoria categoria) {

        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            return "El nombre es obligatorio";
        }

        Categoria resultado = categoriaService.modificarCategoria(id, categoria);

        if (resultado != null) {
            return "Categoria modificada correctamente";
        }

        return "Categoria no encontrada";
    }
}