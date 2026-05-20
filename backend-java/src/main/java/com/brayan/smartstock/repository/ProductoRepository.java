package com.brayan.smartstock.repository;

import com.brayan.smartstock.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findBySku(String sku);

    List<Producto> findByEstadoTrue();

    @Query("SELECT p FROM Producto p WHERE p.stockActual < p.stockMinimo AND p.estado = true")
    List<Producto> findProductosBajoStock();
}
