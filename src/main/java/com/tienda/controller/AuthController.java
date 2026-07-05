package com.tienda.controller;

import javax.validation.Valid;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tienda.model.Admin;
import com.tienda.repository.AdminRepository;

@Controller
public class AuthController {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("admin", new Admin());
        return "auth/registro";
    }

    @PostMapping("/guardar-registro")
    public String guardarRegistro(@Valid @ModelAttribute Admin admin,
                                  BindingResult result,
                                  RedirectAttributes redirectAttributes) {
        if (adminRepository.existsByEmail(admin.getEmail())) {
            result.rejectValue("email", "duplicado", "Este correo ya esta registrado");
        }

        if (result.hasErrors()) {
            return "auth/registro";
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        adminRepository.save(admin);
        redirectAttributes.addFlashAttribute("exito", "Administrador registrado. Ya puedes iniciar sesion.");
        return "redirect:/login";
    }
}
