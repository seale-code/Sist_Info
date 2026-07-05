package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tienda.model.Compra;

public interface CompraRepository extends JpaRepository<Compra, Long> {

    java.util.List<Compra> findAllByOrderByFechaDesc();

    @Query("select sum(c.costoTotal) from Compra c")
    java.math.BigDecimal totalComprado();
}
