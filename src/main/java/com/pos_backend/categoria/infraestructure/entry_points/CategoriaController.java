package com.pos_backend.categoria.infraestructure.entry_points;

import com.pos_backend.categoria.domain.model.Categoria;
import com.pos_backend.categoria.domain.usecase.CategoriaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pos/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaUseCase categoriaUseCase;

    @GetMapping("/listar")
    public ResponseEntity<List<Categoria>> listar() {
        return ResponseEntity.ok(categoriaUseCase.listarCategorias());
    }

    @GetMapping("/buscar/{categoriaId}")
    public ResponseEntity<Categoria> buscar(@PathVariable Long categoriaId) {
        return ResponseEntity.ok(categoriaUseCase.buscarCategoriaPorId(categoriaId));
    }

    @PostMapping("/save")
    public ResponseEntity<Categoria> guardar(@RequestBody Categoria categoria) {
        return ResponseEntity.ok(categoriaUseCase.guardarCategoria(categoria));
    }

    @PutMapping("/actualizar/{categoriaId}")
    public ResponseEntity<Categoria> actualizar(
            @PathVariable Long categoriaId,
            @RequestBody Categoria categoria) {
        return ResponseEntity.ok(categoriaUseCase.actualizarCategoria(categoriaId, categoria));
    }

    @DeleteMapping("/eliminar/{categoriaId}")
    public ResponseEntity<Void> eliminar(@PathVariable Long categoriaId) {
        categoriaUseCase.eliminarCategoria(categoriaId);
        return ResponseEntity.noContent().build();
    }
}