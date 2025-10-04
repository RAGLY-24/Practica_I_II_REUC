package com.upiiz.practica_1_2.Practica_1_2.controller;



import com.upiiz.practica_1_2.Practica_1_2.model.Usuario;
import com.upiiz.practica_1_2.Practica_1_2.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Dentro de la clase UsuarioController.java

    @GetMapping("/")
    public String redirectToLogin() {
        return "redirect:/login";
    }

    @GetMapping("/registro")
    public String showRegistroForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro"; // Devuelve registro.html
    }

    @PostMapping("/registro")
    public String registrar(Usuario usuario) {
        usuarioService.registrar(usuario);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Devuelve login.html
    }

    @PostMapping("/login")
    public String login(@RequestParam String correo, @RequestParam String password, HttpSession session, Model model) {
        Optional<Usuario> usuarioOptional = usuarioService.login(correo, password);
        if (usuarioOptional.isPresent()) {
            session.setAttribute("usuarioLogueado", usuarioOptional.get());
            return "redirect:/categorias"; // Redirige al CRUD después del login
        }
        model.addAttribute("error", "Credenciales incorrectas");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}