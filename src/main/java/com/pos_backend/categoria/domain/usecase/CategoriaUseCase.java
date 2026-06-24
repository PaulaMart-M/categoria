package com.pos_backend.categoria.domain.usecase;

import com.pos_backend.categoria.domain.model.Categoria;
import com.pos_backend.categoria.domain.model.gateway.CategoriaGateway;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
public class CategoriaUseCase {

    private final CategoriaGateway categoriaGateway;

    public List<Categoria> listarCategorias() {
        return categoriaGateway.listarCategoriasActivas();
    }

    public Categoria buscarCategoriaPorId(Long categoriaId) {
        if (categoriaId == null)
            throw new RuntimeException("El id de la categoría es obligatorio");
        Categoria categoria = categoriaGateway.buscarCategoriaPorId(categoriaId);
        if (categoria == null)
            throw new NoSuchElementException("Categoría no encontrada");
        return categoria;
    }

    public Categoria guardarCategoria(Categoria categoria) {
        if (categoria.getNombre() == null || categoria.getNombre().isBlank())
            throw new RuntimeException("El nombre de la categoría es obligatorio");

        if (categoriaGateway.existePorNombre(categoria.getNombre()))
            throw new RuntimeException("Ya existe una categoría con el nombre: " + categoria.getNombre());

        if (categoria.getActivo() == null)
            categoria.setActivo(true);

        return categoriaGateway.guardarCategoria(categoria);
    }

    public Categoria actualizarCategoria(Long categoriaId, Categoria categoria) {
        Categoria existente = categoriaGateway.buscarCategoriaPorId(categoriaId);
        if (existente == null)
            throw new NoSuchElementException("Categoría no encontrada");

        // Solo valida duplicado si el nombre cambió
        if (!existente.getNombre().equalsIgnoreCase(categoria.getNombre())) {
            if (categoriaGateway.existePorNombre(categoria.getNombre()))
                throw new RuntimeException("Ya existe una categoría con el nombre: " + categoria.getNombre());
        }

        categoria.setCategoriaId(categoriaId);
        return categoriaGateway.guardarCategoria(categoria);
    }

    public void eliminarCategoria(Long categoriaId) {
        Categoria existente = categoriaGateway.buscarCategoriaPorId(categoriaId);
        if (existente == null)
            throw new NoSuchElementException("Categoría no encontrada");
        categoriaGateway.eliminarCategoria(categoriaId);
    }
}