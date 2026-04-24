package com.example.projectBackend.Repository;

import com.example.projectBackend.Entity.ProductSpecification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductSpecificationRepository
        extends JpaRepository<ProductSpecification,Long>{
    List<ProductSpecification> findByProduct_Id(Long productId);

}
