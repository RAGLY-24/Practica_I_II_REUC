// src/main/java/com/upiiz/practica_1_2/Practica_1_2/service/CategoriaService.java
package com.upiiz.practica_1_2.Practica_1_2.service;

import com.upiiz.practica_1_2.Practica_1_2.model.Categoria;
import com.upiiz.practica_1_2.Practica_1_2.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service le dice a Spring que esta clase es un componente de servicio (contiene la lógica de negocio)
@Service
public class CategoriaService {

    // @Autowired inyecta una instancia de CategoriaRepository para que podamos usarla
    @Autowired
    private CategoriaRepository categoriaRepository;

    // Método para obtener solo las categorías de un usuario específico
    public List<Categoria> obtenerCategoriasPorUsuarioId(Long userId) {
        return categoriaRepository.findByUserId(userId);
    }

    // Método para guardar una nueva categoría o actualizar una existente
    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    // Método para obtener una categoría por su ID
    public Optional<Categoria> obtenerPorId(Integer id) {
        return categoriaRepository.findById(id);
    }

    // Método para eliminar una categoría por su ID
    public void eliminarPorId(Integer id) {
        categoriaRepository.deleteById(id);
    }
}