package com.pos_backend.categoria.infraestructure.driver_adapters.jpa_repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoriaDataJpaRepository extends JpaRepository<CategoriaData, Long> {
    List<CategoriaData> findByActivoTrue();
    boolean existsByNombreIgnoreCase(String nombre);
}