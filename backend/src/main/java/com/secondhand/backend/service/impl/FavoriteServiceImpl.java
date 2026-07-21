package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.response.AddOrRemoveFavoriteResponse;
import com.secondhand.backend.dto.response.ProductResponse;
import com.secondhand.backend.entity.Favorite;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.enums.ProductStatus;
import com.secondhand.backend.exception.OnlyActiveProductCanBeAddToFavoriteException;
import com.secondhand.backend.exception.ProductNotFoundException;
import com.secondhand.backend.repository.FavoriteRepository;
import com.secondhand.backend.repository.ProductRepository;
import com.secondhand.backend.repository.UserRepository;
import com.secondhand.backend.service.FavoriteService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FavoriteServiceImpl implements FavoriteService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final FavoriteRepository favoriteRepository;

    //constructor
    public FavoriteServiceImpl(UserRepository userRepository ,ProductRepository productRepository , FavoriteRepository favoriteRepository){
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.favoriteRepository = favoriteRepository;
    }

    @Override
    public AddOrRemoveFavoriteResponse addOrRemoveFavorite(Long productId, String username) {

        Optional<User> optionalUser = userRepository.findByUsername(username);
        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException("Username not found");
        }

        User user = optionalUser.get();

        Optional<Product> optionalProduct = productRepository.findById(productId);
        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }

        Product product = optionalProduct.get();

        if (product.getStatus() != ProductStatus.ACTIVE) {
            throw new OnlyActiveProductCanBeAddToFavoriteException("Only active products can be added to favorites");
        }

        AddOrRemoveFavoriteResponse addOrRemoveFavoriteResponse = new AddOrRemoveFavoriteResponse();

        boolean existByProductIdAndUsername = favoriteRepository.existsByUserIdAndProductId(user.getId() ,productId);
        if(existByProductIdAndUsername){

            Favorite favorite = favoriteRepository.findByUserIdAndProductId(user.getId(), productId).get();

            favoriteRepository.delete(favorite);

            addOrRemoveFavoriteResponse.setMessage("Product removed from favorites");
            addOrRemoveFavoriteResponse.setStatus(200);

            return addOrRemoveFavoriteResponse;
        }else {

            Favorite favorite = new Favorite(user, product);

            favoriteRepository.save(favorite);

            addOrRemoveFavoriteResponse.setMessage("Product added to favorites");
            addOrRemoveFavoriteResponse.setStatus(200);
        }

        return addOrRemoveFavoriteResponse;
    }

    @Override
    public List<ProductResponse> getMyFavorites(String username) {

        Optional<User> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException("Username not found");
        }

        User user = optionalUser.get();

        List<Favorite> favorites =
                favoriteRepository.findByUserId(user.getId());

        List<ProductResponse> products = new java.util.ArrayList<>();

        for (Favorite favorite : favorites) {

            Product product = favorite.getProduct();

            ProductResponse response = new ProductResponse();

            response.setId(product.getId());
            response.setTitle(product.getTitle());
            response.setDescription(product.getDescription());
            response.setPrice(product.getPrice());
            response.setStatus(product.getStatus());
            response.setCondition(product.getCondition());

            response.setOwnerId(product.getOwner().getId());
            response.setOwnerUsername(product.getOwner().getUsername());
            response.setOwnerName(product.getOwner().getName());

            response.setCategoryId(product.getCategory().getId());
            response.setCategoryName(product.getCategory().getName());

            response.setCityId(product.getCity().getId());
            response.setCityName(product.getCity().getName());

            products.add(response);
        }

        return products;
    }

}
