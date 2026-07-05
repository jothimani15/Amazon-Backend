package com.example.amazon.Repository;

import com.example.amazon.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Product, Long> {
}
