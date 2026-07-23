package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.request.CreateProductRequest;
import com.secondhand.backend.dto.request.UpdateProductRequest;
import com.secondhand.backend.dto.response.DeleteImageResponse;
import com.secondhand.backend.dto.response.ProductResponse;
import com.secondhand.backend.entity.*;
import com.secondhand.backend.enums.ProductCondition;
import com.secondhand.backend.enums.ProductStatus;
import com.secondhand.backend.exception.*;
import com.secondhand.backend.repository.*;
import com.secondhand.backend.service.FileStorageService;
import com.secondhand.backend.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.parameters.P;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CityRepository cityRepository;
    private final ImageRepository imageRepository;
    private final FileStorageService fileStorageService;

    @Override
    @Transactional
    public ProductResponse createProduct(String username, CreateProductRequest request) {
        User owner = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        if (productRepository.existsByOwnerAndTitle(owner, request.getTitle())) {
            throw new DuplicateProductException();
        }

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException(request.getCategoryId()));

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new CityNotFoundException(request.getCityId()));

        Product product = new Product();
        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCondition(request.getCondition());
        product.setStatus(ProductStatus.PENDING);
        product.setOwner(owner);
        product.setCategory(category);
        product.setCity(city);

        Product savedProduct = productRepository.save(product);

        ProductResponse response = new ProductResponse();
        response.setId(savedProduct.getId());
        response.setTitle(savedProduct.getTitle());
        response.setDescription(savedProduct.getDescription());
        response.setPrice(savedProduct.getPrice());
        response.setStatus(savedProduct.getStatus());
        response.setCondition(savedProduct.getCondition());
        response.setOwnerId(savedProduct.getOwner().getId());
        response.setCategoryId(savedProduct.getCategory().getId());
        response.setCityId(savedProduct.getCity().getId());
        response.setOwnerUsername(owner.getUsername());
        response.setOwnerName(owner.getName());
        response.setCategoryName(category.getName());
        response.setCityName(city.getName());

        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByStatus(ProductStatus status) {
        List<Product> products = productRepository.findByStatus(status);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCondition(ProductCondition condition) {
        List<Product> products = productRepository.findActiveProductsByCondition(condition);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByTitleOrDescription(String text) {
        List<Product> products = productRepository.findActiveProductsByTitleOrDescription(text);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCategory(Long id) {
        List<Product> products = productRepository.findActiveProductsByCategory_Id(id);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCity(Long id) {
        List<Product> products = productRepository.findActiveProductsByCity_Id(id);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // متد جدید برای دریافت آگهی‌های کاربر جاری با استفاده از مپر دقیق
    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getMyAds(String username) {
        List<Product> products = productRepository.findByOwnerUsernameAndStatus(username, ProductStatus.ACTIVE);

        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deleteProduct(Long productId, String username) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("آگهی مورد نظر یافت نشد."));

        // بررسی امنیت: آیا این آگهی متعلق به خود کاربر هست؟
        if (!product.getOwner().getUsername().equals(username)) {
            throw new RuntimeException("شما اجازه حذف این آگهی را ندارید!");
        }

        // تغییر وضعیت به حذف‌شده (Soft Delete)
        product.setStatus(ProductStatus.DELETED);
        productRepository.save(product);
    }

    @Override
    @Transactional
    public void soldProduct(Long productId, String username) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("آگهی مورد نظر یافت نشد."));

        // بررسی امنیت: آیا این آگهی متعلق به خود کاربر هست؟
        if (!product.getOwner().getUsername().equals(username)) {
            throw new RuntimeException("شما اجازه فروش این آگهی را ندارید!");
        }

        // تغییر وضعیت به حذف‌شده (Soft Delete)
        product.setStatus(ProductStatus.SOLD);
        productRepository.save(product);
    }

    // مپر دقیق برای تبدیل Entity به Response
    private ProductResponse mapToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setTitle(product.getTitle());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());

        if (product.getStatus() != null) {
            response.setStatus(product.getStatus());
        }

        if (product.getCondition() != null) {
            response.setCondition(product.getCondition());
        }

        if (product.getOwner() != null) {
            response.setOwnerId(product.getOwner().getId());
            response.setOwnerUsername(product.getOwner().getUsername());
            response.setOwnerName(product.getOwner().getName());
        }

        if (product.getCategory() != null) {
            response.setCategoryId(product.getCategory().getId());
            response.setCategoryName(product.getCategory().getName());
        }

        if (product.getCity() != null) {
            response.setCityId(product.getCity().getId());
            response.setCityName(product.getCity().getName());
        }

        List<String> imageUrls = new ArrayList<>();
        if (product.getImages() != null) {
            for (Image image : product.getImages()) {
                String imageUrl = "/uploads/products/" + image.getFileName();
                imageUrls.add(imageUrl);
            }
        }
        response.setImageUrls(imageUrls);

        return response;
    }

    @Override
    public ProductResponse getProductForEdit(Long productId, String username) {
        Product product = productRepository.findByIdAndOwnerUsername(productId, username)
                .orElseThrow(() -> new RuntimeException("آگهی پیدا نشد یا اجازه دسترسی ندارید."));

        return mapToResponse(product);
    }

    @Override
    public List<String> uploadImages(Long productId, String username, List<MultipartFile> files) throws IOException {
        Product product = productRepository.findById(productId).orElse(null);

        if (product == null) {
            throw new ProductNotFoundException("Product not found");
        }

        String ownerUsername = product.getOwner().getUsername();

        if (!ownerUsername.equals(username)) {
            throw new CannotAccessThisAdException("You are not allowed to upload images for this product");
        }

        List<String> imageUrls = new ArrayList<>();
        for (MultipartFile file : files) {

            //فایل داخل پوشه ی مربوطه ذخیره میشه و اسم فایل برگردونده میشه که البته یک اسم رندوم هست
            String fileName = fileStorageService.saveFile(file);

            Image image = new Image();
            image.setFileName(fileName);
            image.setFilePath("uploads/products/" + fileName);
            image.setContentType(file.getContentType());//نوع فایل
            image.setFileSize(file.getSize());
            image.setProduct(product);

            imageRepository.save(image);

            String imageUrl = "/uploads/products/" + fileName;
            imageUrls.add(imageUrl);
        }

        return imageUrls;
    }

    @Override
    public DeleteImageResponse deleteImage(Long productId, String username, String imageUrl) {

        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException("Product not found");
        }

        Product product = optionalProduct.get();

        Optional<User> optionalUser = userRepository.findByUsername(username);
        if (optionalProduct.isEmpty()) {
            throw new UsernameNotFoundException("Username not found");
        }

        User user = optionalUser.get();

        if (!product.getOwner().getId().equals(user.getId())) {
            throw new CannotAccessThisAdException("You can not access this Ad");
        }

        String fileName = imageUrl.substring(imageUrl.lastIndexOf("/") + 1);

        Optional<Image> optionalImage = imageRepository.findByFileName(fileName);
        if (optionalImage.isEmpty()) {
            throw new ImageNotFoundException("Image not found");
        }

        Image image = optionalImage.get();

        if (!image.getProduct().getId().equals(productId)) {
            throw new CannotAccessThisAdException("This image does not belong to this product");
        }

        Path filePath = Paths.get("uploads/products").resolve(fileName);

        try {
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new CannotRemoveFileException("Can not remove file");
        }

        imageRepository.delete(image);

        DeleteImageResponse response = new DeleteImageResponse();
        response.setStatus(200);
        response.setMessage("Image deleted successfully");

        return response;
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(Long productId, String username, UpdateProductRequest request) {
        // پیدا کردن محصول
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // احراز هویت: فقط صاحب آگهی می‌تواند آن را ویرایش کند
        if (!product.getOwner().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized");
        }

        // به‌روزرسانی فیلدها
        product.setTitle(request.getTitle());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setCondition(request.getCondition());

        // پیدا کردن و ست کردن موجودیت‌های جدید
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new RuntimeException("City not found"));
        product.setCity(city);

        // تغییر وضعیت به PENDING
        product.setStatus(ProductStatus.PENDING);

        productRepository.save(product);

        return mapToResponse(product);
    }


}
