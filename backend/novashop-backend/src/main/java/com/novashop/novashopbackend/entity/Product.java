package com.novashop.novashopbackend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id") // int, PK
    private Long id;

    @Column(name = "name", nullable = false, length = 100) // string
    private String name;

    @Column(name = "description", columnDefinition = "TEXT") // text
    private String description;

    @Column(name = "price", nullable = false, precision = 10, scale = 2) // decimal
    private BigDecimal price;

    @Column(name = "stock_quantity") // int
    private Integer stockQuantity;

    @Column(name = "image_url", length = 255) // string
    private String imageUrl;

    // Şimdilik sadece id tutalım, sonra Category entity ile ilişkiye çeviririz
    @Column(name = "category_id") // int, FK
    private Long categoryId;

    @Column(name = "created_at")
    private LocalDateTime createdAt; // datetime

    @Column(name = "updated_at")
    private LocalDateTime updatedAt; // datetime

    @Column(name = "is_active")
    private Boolean isActive; // boolean

    public Product() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }
}
