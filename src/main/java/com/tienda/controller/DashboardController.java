package com.tienda.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tienda.model.Producto;
import com.tienda.repository.CompraRepository;
import com.tienda.repository.ProductoRepository;
import com.tienda.repository.VentaRepository;

@Controller
public class DashboardController {

    private final ProductoRepository productoRepository;
    private final VentaRepository ventaRepository;
    private final CompraRepository compraRepository;

    public DashboardController(ProductoRepository productoRepository,
                               VentaRepository ventaRepository,
                               CompraRepository compraRepository) {
        this.productoRepository = productoRepository;
        this.ventaRepository = ventaRepository;
        this.compraRepository = compraRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        java.util.List<Producto> productos = productoRepository.findByActivoTrueOrderByNombreAsc();
        long stockBajo = productos.stream()
                .filter(producto -> producto.getStock() <= producto.getStockMinimo())
                .count();
        int unidades = productos.stream().mapToInt(Producto::getStock).sum();
        BigDecimal totalVendido = ventaRepository.totalVendido();
        BigDecimal totalComprado = compraRepository.totalComprado();

        model.addAttribute("productosActivos", productos.size());
        model.addAttribute("stockBajo", stockBajo);
        model.addAttribute("unidades", unidades);
        model.addAttribute("ventas", ventaRepository.count());
        model.addAttribute("totalVendido", totalVendido == null ? BigDecimal.ZERO : totalVendido);
        model.addAttribute("compras", compraRepository.count());
        model.addAttribute("totalComprado", totalComprado == null ? BigDecimal.ZERO : totalComprado);
        model.addAttribute("productos", productos);
        return "dashboard";
    }
}
