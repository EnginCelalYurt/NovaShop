package com.novashop.novashopbackend.repository;

import com.novashop.novashopbackend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
