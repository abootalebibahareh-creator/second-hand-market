package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.request.SellerRatingRequest;
import com.secondhand.backend.dto.response.SellerRatingResponse;
import com.secondhand.backend.dto.response.SellerRatingSummaryResponse;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.SellerRating;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.exception.CannotRateYourOwnProductException;
import com.secondhand.backend.exception.DuplicateSellerRatingException;
import com.secondhand.backend.exception.InvalidUsernameException;
import com.secondhand.backend.exception.ProductNotFoundException;
import com.secondhand.backend.repository.ProductRepository;
import com.secondhand.backend.repository.SellerRatingRepository;
import com.secondhand.backend.repository.UserRepository;
import com.secondhand.backend.service.SellerRatingService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SellerRatingServiceImpl implements SellerRatingService {

    private final UserRepository userRepository;
    private final SellerRatingRepository sellerRatingRepository;
    private final ProductRepository productRepository;

    //constructor
    public SellerRatingServiceImpl(UserRepository userRepository ,SellerRatingRepository sellerRatingRepository ,ProductRepository productRepository){
        this.productRepository = productRepository;
        this.sellerRatingRepository = sellerRatingRepository;
        this.userRepository = userRepository;
    }


    @Override
    public SellerRatingResponse addRating(String username, SellerRatingRequest request) {

        Optional<User> optionalUser = userRepository.findByUsername(username);
        if(username.isEmpty()){
            throw new InvalidUsernameException("Username not found");
        }
        User user = optionalUser.get();

        Optional<Product> optionalProduct = productRepository.findById(request.getProductId());
        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }

        Product product = optionalProduct.get();

        if(product.getOwner().getId().equals(user.getId())){
            throw new CannotRateYourOwnProductException("Can not rate your own product");
        }

        boolean alreadyRated = sellerRatingRepository.existsByProductAndBuyer(product, user);

        if (alreadyRated) {
            throw new DuplicateSellerRatingException("You have already rated this product");
        }

        SellerRating sellerRating = new SellerRating();
        sellerRating.setBuyer(user);
        sellerRating.setSeller(product.getOwner());
        sellerRating.setComment(request.getComment());
        sellerRating.setProduct(product);
        sellerRating.setScore(request.getScore());

        sellerRatingRepository.save(sellerRating);

        SellerRatingResponse response = new SellerRatingResponse();

        response.setStatus(200);
        response.setMessage("Rating submitted successfully");
        response.setScore(sellerRating.getScore());

        return response;
    }

    @Override
    public SellerRatingSummaryResponse getSellerRatingSummary(Long sellerId) {

        java.util.List<SellerRating> ratings = sellerRatingRepository.findBySellerId(sellerId);

        Long totalRatings = sellerRatingRepository.countBySellerId(sellerId);

        SellerRatingSummaryResponse response = new SellerRatingSummaryResponse();

        if (totalRatings == 0) {
            response.setAverageScore(0.0);
            response.setTotalRatings(0L);
            return response;
        }

        long sum = 0;

        for (SellerRating rating : ratings) {
            sum += rating.getScore();
        }

        double averageScore = (double) sum / totalRatings;

        response.setAverageScore(averageScore);
        response.setTotalRatings(totalRatings);

        return response;
    }
}
