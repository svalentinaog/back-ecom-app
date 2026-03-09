package com.sena.ecommerce.controller;

import com.sena.ecommerce.model.Product;
import com.sena.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para gestionar las operaciones CRUD de los Productos.
 * Aquí definimos las rutas (URLs) para que el frontend se comunique con el backend.
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Permite que tu frontend acceda a esta API sin bloqueos de seguridad (CORS)
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // 1. LEER TODOS LOS PRODUCTOS (Read) - Método GET
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll(); // Busca todos en la base de datos
    }

    // 2. LEER UN PRODUCTO ESPECÍFICO (Read) - Método GET
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.notFound().build(); // Devuelve error 404 si no existe
        }
    }

    // 3. CREAR UN PRODUCTO (Create) - Método POST
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product); // Guarda el nuevo producto
    }

    // 4. ACTUALIZAR UN PRODUCTO (Update) - Método PUT
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        
        if (optionalProduct.isPresent()) {
            Product existingProduct = optionalProduct.get();
            // Actualizamos los datos con lo que llega desde el frontend
            existingProduct.setName(productDetails.getName());
            existingProduct.setDescription(productDetails.getDescription());
            existingProduct.setPrice(productDetails.getPrice());
            existingProduct.setDiscountPercentage(productDetails.getDiscountPercentage());
            existingProduct.setRating(productDetails.getRating());
            existingProduct.setStock(productDetails.getStock());
            
            Product updatedProduct = productRepository.save(existingProduct);
            return ResponseEntity.ok(updatedProduct);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. BORRAR UN PRODUCTO (Delete) - Método DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}