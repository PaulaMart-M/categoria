package com.pos_backend.categoria.domain.model;



import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Categoria {
    private Long categoriaId;
    private String nombre;
    private String descripcion;
    private String icono;
    private Boolean activo;
}