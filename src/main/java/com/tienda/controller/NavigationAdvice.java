package com.tienda.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class NavigationAdvice {

    @ModelAttribute("active")
    public String activeSection(HttpServletRequest request) {
        String uri = request.getRequestURI();
        if (uri.startsWith("/productos")) {
            return "productos";
        }
        if (uri.startsWith("/ventas")) {
            return "ventas";
        }
        if (uri.startsWith("/compras")) {
            return "compras";
        }
        return "dashboard";
    }
}
