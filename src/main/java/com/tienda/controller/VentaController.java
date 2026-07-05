package com.tienda.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tienda.repository.ProductoRepository;
import com.tienda.repository.VentaRepository;
import com.tienda.service.VentaService;

@Controller
public class VentaController {

    private final ProductoRepository productoRepository;
    private final VentaRepository ventaRepository;
    private final VentaService ventaService;

    public VentaController(ProductoRepository productoRepository,
                           VentaRepository ventaRepository,
                           VentaService ventaService) {
        this.productoRepository = productoRepository;
        this.ventaRepository = ventaRepository;
        this.ventaService = ventaService;
    }

    @GetMapping("/ventas")
    public String ventas(Model model) {
        model.addAttribute("productos", productoRepository.findByActivoTrueOrderByNombreAsc());
        model.addAttribute("ventas", ventaRepository.findAllByOrderByFechaDesc());
        return "ventas/lista";
    }

    @PostMapping("/ventas/registrar")
    public String registrar(@RequestParam Long productoId,
                            @RequestParam int cantidad,
                            RedirectAttributes redirectAttributes) {
        try {
            ventaService.registrarVenta(productoId, cantidad);
            redirectAttributes.addFlashAttribute("exito", "Venta registrada y stock actualizado.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/ventas";
    }
}
