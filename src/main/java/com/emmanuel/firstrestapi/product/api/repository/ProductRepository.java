package com.emmanuel.firstrestapi.product.repository;

import com.emmanuel.firstrestapi.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
