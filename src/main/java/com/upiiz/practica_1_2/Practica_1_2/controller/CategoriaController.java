// src/main/java/com/upiiz/practica_1_2/Practica_1_2/controller/CategoriaController.java
package com.upiiz.practica_1_2.Practica_1_2.controller;

import com.upiiz.practica_1_2.Practica_1_2.model.Categoria;
import com.upiiz.practica_1_2.Practica_1_2.model.Usuario;
import com.upiiz.practica_1_2.Practica_1_2.service.CategoriaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

// @Controller indica que esta clase es un controlador de Spring MVC
// @RequestMapping("/categorias") establece una ruta base para todas las URLs de este controlador
@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    // --- LISTAR CATEGORÍAS (READ) ---
    // Mapeado a GET /categorias
    @GetMapping
    public String listarCategorias(HttpSession session, Model model) {
        // 1. Proteger la ruta: verificar si el usuario ha iniciado sesión
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
        if (usuarioLogueado == null) {
            return "redirect:/login"; // Si no hay sesión, redirige al login
        }

        // 2. Obtener las categorías solo para el usuario logueado
        model.addAttribute("categorias", categoriaService.obtenerCategoriasPorUsuarioId(usuarioLogueado.getId()));
        return "categorias"; // Devuelve la vista categorias.html
    }

    // --- CREAR NUEVA CATEGORÍA ---
    // Mapeado a GET /categorias/nuevo
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }
        model.addAttribute("categoria", new Categoria());
        return "categoria-form"; // Devuelve la vista del formulario
    }

    // --- GUARDAR CATEGORÍA (CREATE / UPDATE) ---
    // Mapeado a POST /categorias/guardar
    @PostMapping("/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria, HttpSession session) {
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
        if (usuarioLogueado == null) {
            return "redirect:/login";
        }

        // 3. ASIGNAR EL USUARIO: Antes de guardar, asignamos el ID del usuario logueado a la categoría
        categoria.setUserId(usuarioLogueado.getId());
        categoriaService.guardar(categoria);
        return "redirect:/categorias"; // Redirige a la lista para ver el cambio
    }

    // --- EDITAR CATEGORÍA ---
    // Mapeado a GET /categorias/editar/{id}
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }
        Optional<Categoria> categoria = categoriaService.obtenerPorId(id);
        // Usamos .ifPresent para agregar el atributo solo si la categoría existe
        categoria.ifPresent(cat -> model.addAttribute("categoria", cat));
        return "categoria-form";
    }

    // --- ELIMINAR CATEGORÍA (DELETE) ---
    // Mapeado a GET /categorias/eliminar/{id}
    @GetMapping("/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }
        categoriaService.eliminarPorId(id);
        return "redirect:/categorias";
    }
}