package com.secondhand.backend.repository;

import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.enums.ProductCondition;
import com.secondhand.backend.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByOwnerAndTitle(User owner, String title);
    List<Product> findByStatus(ProductStatus status);

    @Query("""
    SELECT p FROM Product p
    WHERE p.status = com.secondhand.backend.enums.ProductStatus.ACTIVE
    AND (
        LOWER(p.title) LIKE LOWER(CONCAT('%', :text, '%'))
        OR LOWER(p.description) LIKE LOWER(CONCAT('%', :text, '%'))
    )
""")
    List<Product> findActiveProductsByTitleOrDescription(@Param("text") String text);



    List<Product> findByOwnerUsernameAndStatus(String username, ProductStatus status);
    Optional<Product> findByIdAndOwnerUsername(Long id, String username);

    @Query("""
       SELECT p
       FROM Product p
       WHERE p.status = com.secondhand.backend.enums.ProductStatus.ACTIVE
         AND p.condition = :condition
       """)
    List<Product> findActiveProductsByCondition(
            @Param("condition") ProductCondition condition
    );

    @Q@Query("""
       SELECT p
       FROM Product p
       WHERE p.status = com.secondhand.backend.enums.ProductStatus.ACTIVE
         AND p.category.id = :categoryId
       """)
    List<Product> findActiveProductsByCategoryId(
            @Param("categoryId") Long categoryId
    );

    @Query("""
       SELECT p
       FROM Product p
       WHERE p.status = com.secondhand.backend.enums.ProductStatus.ACTIVE
         AND p.city.id = :cityId
       """)
    List<Product> findActiveProductsByCityId(
            @Param("cityId") Long cityId
    );

}
