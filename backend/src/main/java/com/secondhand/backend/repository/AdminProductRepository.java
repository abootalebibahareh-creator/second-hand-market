package com.secondhand.backend.repository;

import com.secondhand.backend.entity.Product;
import com.secondhand.backend.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminProductRepository extends JpaRepository<Product ,Long> {

    List<Product> findByStatus(ProductStatus status);
}
