package com.secondhand.backend.service;

import com.secondhand.backend.dto.AddOrRemoveFavoriteResponse;
import com.secondhand.backend.dto.response.ProductResponse;
import com.secondhand.backend.entity.Favorite;

import java.util.List;

public interface FavoriteService {

    AddOrRemoveFavoriteResponse addOrRemoveFavorite(Long productId ,String username);

    List<ProductResponse> getMyFavorites(String username);

}
