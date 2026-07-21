package com.secondhand.backend.repository;

import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByOwnerAndTitle(User owner, String title);
    List<Product> findByStatus(ProductStatus status);
    List<Product> findByOwnerUsernameAndStatus(String username, ProductStatus status);
    Optional<Product> findByIdAndOwnerUsername(Long id, String username);

}
