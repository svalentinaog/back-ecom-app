package com.sena.ecommerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidad Producto que representa la tabla en la base de datos.
 * Contiene los atributos básicos mostrados en el diseño de Figma.
 */
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Identificador único autoincrementable

    private String name;
    private String description;
    private Double price;
    private Double discountPercentage;
    private Double rating;
    private Integer stock;

    // Constructor vacío (obligatorio para que Spring Boot funcione)
    public Product() {
    }

    // --- GETTERS Y SETTERS ---
    // (Estos métodos permiten leer y modificar los datos desde otras partes del código)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Double getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(Double discountPercentage) { this.discountPercentage = discountPercentage; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}