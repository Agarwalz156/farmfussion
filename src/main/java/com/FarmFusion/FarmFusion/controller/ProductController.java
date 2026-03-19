package com.FarmFusion.FarmFusion.controller;

import com.FarmFusion.FarmFusion.entity.Products;
import com.FarmFusion.FarmFusion.Service.Productservice;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final Productservice service;

    public ProductController(Productservice service) {
        this.service = service;
    }

    // Add Product (POST)
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<Products> addProduct(@Valid @RequestBody Products product) {
        Products savedProduct = service.create(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    // Get All Products (GET)
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<List<Products>> getAllProducts() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/paged")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> getProductsPaged(@RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getAllPaged(page, size));
    }

    // Get Product by ID (GET)
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<Products> getProductById(@PathVariable Long id) {
        Products product = service.getById(id);
        return ResponseEntity.ok(product);
    }

    // Update Product (PUT)
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<Products> updateProduct(@PathVariable Long id, @Valid @RequestBody Products updatedProduct) {
        Products product = service.update(id, updatedProduct);
        return ResponseEntity.ok(product);
    }

    // Delete Product (DELETE)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
