package com.duoc.GamerHeaven.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "VIDEOJUEGO")
public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;

    @Column(name = "TITULO", nullable = false, length = 200)
    private String titulo;

    @Column(name = "PRECIO", nullable = false)
    private int precio;

    @Column(name = "PLATAFORMA", nullable = false, length = 100)
    private String plataforma;

    @Column(name = "DISPONIBILIDAD", nullable = false)
    private boolean disponibilidad;

    // Constructor vacio (requerido por JPA)
    public Videojuego() {
    }

    // Constructor con todos los campos
    public Videojuego(int id, String titulo, int precio, String plataforma, boolean disponibilidad) {
        this.id = id;
        this.titulo = titulo;
        this.precio = precio;
        this.plataforma = plataforma;
        this.disponibilidad = disponibilidad;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    @Override
    public String toString() {
        return "Videojuego{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", precio=" + precio +
                ", plataforma='" + plataforma + '\'' +
                ", disponibilidad=" + disponibilidad +
                '}';
    }
}
