package com.tienda.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tienda.model.Producto;
import com.tienda.model.Venta;
import com.tienda.repository.ProductoRepository;
import com.tienda.repository.VentaRepository;

@Service
public class VentaService {

    private final ProductoRepository productoRepository;
    private final VentaRepository ventaRepository;

    public VentaService(ProductoRepository productoRepository, VentaRepository ventaRepository) {
        this.productoRepository = productoRepository;
        this.ventaRepository = ventaRepository;
    }

    @Transactional
    public void registrarVenta(Long productoId, int cantidad) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        if (producto.getStock() < cantidad) {
            throw new IllegalArgumentException("No hay suficiente stock disponible");
        }

        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);

        Venta venta = new Venta();
        venta.setProducto(producto);
        venta.setCantidad(cantidad);
        venta.setTotal(producto.getPrecio().multiply(BigDecimal.valueOf(cantidad)));
        ventaRepository.save(venta);
    }
}
