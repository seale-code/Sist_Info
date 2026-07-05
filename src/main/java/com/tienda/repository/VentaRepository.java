package com.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tienda.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    java.util.List<Venta> findAllByOrderByFechaDesc();

    @Query("select sum(v.total) from Venta v")
    java.math.BigDecimal totalVendido();
}
