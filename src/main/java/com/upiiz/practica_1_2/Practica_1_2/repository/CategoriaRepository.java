package com.upiiz.practica_1_2.Practica_1_2.repository;




import com.upiiz.practica_1_2.Practica_1_2.model.Categoria;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository
public class CategoriaRepository {
    private static final List<Categoria> categorias = new ArrayList<>();
    private static final AtomicInteger counter = new AtomicInteger();

    public List<Categoria> findByUserId(Long userId) {
        return categorias.stream()
                .filter(cat -> cat.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    public Categoria save(Categoria categoria) {
        if (categoria.getId() == null) {
            categoria.setId(counter.incrementAndGet());
        }
        categorias.removeIf(c -> c.getId().equals(categoria.getId()));
        categorias.add(categoria);
        return categoria;
    }

    public Optional<Categoria> findById(Integer id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public void deleteById(Integer id) {
        categorias.removeIf(c -> c.getId().equals(id));
    }
}