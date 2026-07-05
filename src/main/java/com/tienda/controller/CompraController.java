package com.tienda.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tienda.repository.CompraRepository;
import com.tienda.repository.ProductoRepository;
import com.tienda.service.CompraService;

@Controller
public class CompraController {

    private final ProductoRepository productoRepository;
    private final CompraRepository compraRepository;
    private final CompraService compraService;

    public CompraController(ProductoRepository productoRepository,
                            CompraRepository compraRepository,
                            CompraService compraService) {
        this.productoRepository = productoRepository;
        this.compraRepository = compraRepository;
        this.compraService = compraService;
    }

    @GetMapping("/compras")
    public String compras(Model model) {
        model.addAttribute("productos", productoRepository.findByActivoTrueOrderByNombreAsc());
        model.addAttribute("compras", compraRepository.findAllByOrderByFechaDesc());
        return "compras/lista";
    }

    @PostMapping("/compras/registrar")
    public String registrar(@RequestParam Long productoId,
                            @RequestParam int cantidad,
                            @RequestParam BigDecimal costoTotal,
                            RedirectAttributes redirectAttributes) {
        try {
            compraService.registrarCompra(productoId, cantidad, costoTotal);
            redirectAttributes.addFlashAttribute("exito", "Compra registrada y stock actualizado.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/compras";
    }
}
