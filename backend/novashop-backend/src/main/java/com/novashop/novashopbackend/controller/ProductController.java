package com.novashop.novashopbackend.controller;

import com.novashop.novashopbackend.entity.Product;
import com.novashop.novashopbackend.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/products")
// React dev server'dan (localhost:3000) istek gelsin diye:
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // 1) Tüm ürünleri listele: GET /api/products
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    // 2) Yeni ürün ekle: POST /api/products
    @PostMapping
    public Product create(@RequestBody Product product) {
        // Güvenlik: client id gönderse bile yeni kayıt olsun
        product.setId(null);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        return repo.save(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product updated) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setStockQuantity(updated.getStockQuantity());
        existing.setImageUrl(updated.getImageUrl());
        existing.setCategoryId(updated.getCategoryId());
        existing.setIsActive(updated.getIsActive());
        existing.setUpdatedAt(LocalDateTime.now());

        return repo.save(existing);
    }

}
