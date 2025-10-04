// src/main/java/com/upiiz/practica_1_2/Practica_1_2/model/Categoria.java
package com.upiiz.practica_1_2.Practica_1_2.model;

public class Categoria {
    private Integer id;
    private String nombre;
    private Long userId;

    // Constructores...
    public Categoria() {}

    public Categoria(Integer id, String nombre, Long userId) {
        this.id = id;
        this.nombre = nombre;
        this.userId = userId;
    }

    // --- GETTERS Y SETTERS (ESTO ES LO QUE FALTA) ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}