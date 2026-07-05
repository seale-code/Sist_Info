package com.tienda.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.model.Compra;
import com.tienda.model.Producto;
import com.tienda.repository.CompraRepository;
import com.tienda.repository.ProductoRepository;

@Service
public class CompraService {

    private final ProductoRepository productoRepository;
    private final CompraRepository compraRepository;

    public CompraService(ProductoRepository productoRepository, CompraRepository compraRepository) {
        this.productoRepository = productoRepository;
        this.compraRepository = compraRepository;
    }

    @Transactional
    public void registrarCompra(Long productoId, int cantidad, BigDecimal costoTotal) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        if (costoTotal == null || costoTotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El costo total no puede ser negativo");
        }

        producto.setStock(producto.getStock() + cantidad);
        productoRepository.save(producto);

        Compra compra = new Compra();
        compra.setProducto(producto);
        compra.setCantidad(cantidad);
        compra.setCostoTotal(costoTotal);
        compraRepository.save(compra);
    }
}
