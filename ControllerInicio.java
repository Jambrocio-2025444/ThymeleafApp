package com.joseAmbrocio.Thymeleaf.controller;

import com.joseAmbrocio.Thymeleaf.model.Usuario;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControllerInicio {

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/login";
        }

        String username = (String) session.getAttribute("username");
        Usuario usuarioActual = (Usuario) session.getAttribute("usuario");

        model.addAttribute("mensaje", "Bienvenido a Spring Boot con Thymeleaf");
        model.addAttribute("username", username);
        model.addAttribute("usuarioActual", usuarioActual);
        model.addAttribute("usuarios", java.util.List.of(
                new Usuario("Ana", "ana@mail.com", 28),
                new Usuario("Luis", "luis@mail.com", 32),
                new Usuario("Jose", "Jose@mail.com", 17)
        ));
        return "index";
    }

    @GetMapping("/saludo")
    public String mostrarFormulario(HttpSession session) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/login";
        }
        return "saludo";
    }

    @PostMapping("/saludo")
    public String procesarSaludo(@RequestParam String nombre, Model model, HttpSession session) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/login";
        }
        model.addAttribute("nombre", nombre);
        model.addAttribute("mensajePersonalizado", "¡Hola " + nombre + "! Bienvenido a Thymeleaf.");
        return "saludo";
    }
}
