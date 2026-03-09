package com.sena.ecommerce.repository;

import com.sena.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Product.
 * Esta interfaz hereda de JpaRepository, lo que nos proporciona 
 * automáticamente todos los métodos básicos del CRUD.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // ¡Literalmente no tienes que escribir nada más aquí adentro!
    // Spring Boot hace todo el trabajo pesado por detrás.

}