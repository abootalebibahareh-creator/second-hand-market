package com.secondhand.backend.repository;

import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.SellerRating;
import com.secondhand.backend.entity.User;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SellerRatingRepository extends JpaRepository<SellerRating ,Long> {

    boolean existsByProductAndBuyer(Product product , User user);

    List<SellerRating> findBySellerId (Long sellerId);

    long countBySellerId(Long sellerId);

}
