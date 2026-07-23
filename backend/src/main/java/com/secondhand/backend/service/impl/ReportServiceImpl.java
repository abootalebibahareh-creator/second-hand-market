package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.response.ReportResponse;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.enums.ProductStatus;
import com.secondhand.backend.repository.ProductRepository;
import com.secondhand.backend.repository.UserRepository;
import com.secondhand.backend.service.ReportService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    //constructor
    public ReportServiceImpl(UserRepository userRepository , ProductRepository productRepository){
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    public ReportResponse reportForAdmin() {

        List<User> users = userRepository.findAll();
        List<User> blockUser = userRepository.findByEnabledFalse();
        List<Product> products = productRepository.findAll();
        List<Product> pendingProduct = productRepository.findByStatus(ProductStatus.PENDING);
        List<Product> rejectedProduct = productRepository.findByStatus(ProductStatus.REJECTED);
        List<Product> activeProduct = productRepository.findByStatus(ProductStatus.ACTIVE);

        ReportResponse response = new ReportResponse();
        response.setNumberOfActiveAds(activeProduct.size());
        response.setNumberOfAds(products.size());
        response.setNumberOfBlockedUser(blockUser.size());
        response.setNumberOfPendingAds(pendingProduct.size());
        response.setNumberOfRejectedAds(rejectedProduct.size());
        response.setNumberOfUsers(users.size());

        return response;

    }
}
