package com.example.projectBackend.Repository;

import com.example.projectBackend.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.*;

public interface ProductImageRepository extends JpaRepository<Product, Image> {
}
