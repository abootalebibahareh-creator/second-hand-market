package com.secondhand.backend.service;

import com.secondhand.backend.dto.response.AddOrRemoveFavoriteResponse;
import com.secondhand.backend.dto.response.ProductResponse;

import java.util.List;

public interface FavoriteService {

    AddOrRemoveFavoriteResponse addOrRemoveFavorite(Long productId ,String username);

    List<ProductResponse> getMyFavorites(String username);

}
