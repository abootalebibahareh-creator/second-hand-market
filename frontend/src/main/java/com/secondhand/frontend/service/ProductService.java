package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.secondhand.frontend.dto.request.CreateProductRequest;
import com.secondhand.frontend.dto.request.DeleteImageRequest;
import com.secondhand.frontend.dto.request.UpdateProductRequest;
import com.secondhand.frontend.dto.response.*;
import com.secondhand.frontend.enums.ProductCondition;
import com.secondhand.frontend.enums.ProductStatus;
import com.secondhand.frontend.session.SessionManager;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

public class ProductService {

    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final String BASE_URL = "http://localhost:8080";

    private final Gson gson = new Gson();

    public ProductResponse createProduct(CreateProductRequest createProductRequest) {
        ProductResponse productResponse = new ProductResponse();

        try {
            String json = gson.toJson(createProductRequest);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            productResponse = gson.fromJson(response.body(), ProductResponse.class);

            if (productResponse == null) {
                productResponse = new ProductResponse();
            }
            productResponse.setHttpStatus(response.statusCode());

            if (response.statusCode() == 201 && (productResponse.getMessage() == null || productResponse.getMessage().isBlank())) {
                productResponse.setMessage("Product created successfully");
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            productResponse.setHttpStatus(403);
            productResponse.setMessage("Connection Error");
        }

        return productResponse;
    }

    // متد جدید جهت دریافت لیست آگهی‌های اختصاصی کاربر لاگین شده
    public List<ProductResponse> getMyAds() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/my-ads"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {}.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch my ads: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public List<ProductResponse> getProductsByStatus(ProductStatus status) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/status?status=" + status.name()))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {}.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch products: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public List<ProductResponse> getProductsByCondition(ProductCondition condition) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/condition?condition=" + condition.name()))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {}.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch products: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }


    public List<ProductResponse> getProductsByTitleOrDescription(String text) {
        try {
            String encodedText = URLEncoder.encode(text, StandardCharsets.UTF_8);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products/search?text=" + encodedText))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {
                }.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch products: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }
    public List<ProductResponse> getProductsByCategory(Long id) {
        return search("category/",id);
    }
    public List<ProductResponse> getProductsByCity(Long id) {
        return search("city/",id);
    }

    private List<ProductResponse> search (String type,Long id){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products/"+type+id ))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {
                }.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch products: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public boolean deleteProduct(Long productId) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products/" + productId + "/delete"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.noBody()) // ارسال درخواست بدون بادی به متد PUT
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // بازگرداندن وضعیت موفقیت (کد وضعیت ۲۰۰)
            return response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean soldProduct(Long productId) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products/" + productId + "/sold"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.noBody()) // ارسال درخواست بدون بادی به متد PUT
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // بازگرداندن وضعیت موفقیت (کد وضعیت ۲۰۰)
            return response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ProductResponse updateProduct(Long productId, UpdateProductRequest request) {
        ProductResponse productResponse = new ProductResponse();

        try {
            String json = gson.toJson(request);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/" + productId))
                    .header("Authorization", "Bearer " + SessionManager.getToken()) // استفاده درست و استاتیک از SessionManager
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            productResponse = gson.fromJson(response.body(), ProductResponse.class);

            if (productResponse == null) {
                productResponse = new ProductResponse();
            }
            productResponse.setHttpStatus(response.statusCode());

            if (response.statusCode() == 200 && (productResponse.getMessage() == null || productResponse.getMessage().isBlank())) {
                productResponse.setMessage("Product updated successfully");
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            productResponse.setHttpStatus(403); // یا هر کد خطای اتصالی که مد نظرت است
            productResponse.setMessage("Connection Error");
        }

        return productResponse;
    }

    public boolean uploadImage(Long productId, File imageFile) {

        try {

            String boundary = "----Boundary" + System.currentTimeMillis();

            byte[] fileBytes = Files.readAllBytes(imageFile.toPath());

            String fileName = imageFile.getName();

            //تشخیص نوع فایل
            String mimeType = Files.probeContentType(imageFile.toPath());

            if (mimeType == null) {
                //اگر نوع فایل پیدا نشد یک فایل باینری معمولی می ذاریم
                mimeType = "application/octet-stream";
            }

            String partHeader = "--" + boundary + "\r\n" + "Content-Disposition: form-data; name=\"files\"; filename=\"" + fileName + "\"\r\n" + "Content-Type: " + mimeType + "\r\n\r\n";
            //پایان muitiple file
            String closing = "\r\n--" + boundary + "--\r\n";

            byte[] headerBytes = partHeader.getBytes();
            byte[] closingBytes = closing.getBytes();

            byte[] body = new byte[headerBytes.length + fileBytes.length + closingBytes.length];

            System.arraycopy(headerBytes, 0, body, 0, headerBytes.length);

            System.arraycopy(fileBytes, 0, body, headerBytes.length, fileBytes.length);

            System.arraycopy(closingBytes, 0, body, headerBytes.length + fileBytes.length, closingBytes.length);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/" + productId + "/images"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "multipart/form-data; boundary=" + boundary)
                    .POST(HttpRequest.BodyPublishers.ofByteArray(body))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Image upload status: " + response.statusCode());
            System.out.println("Image upload response: " + response.body());

            return response.statusCode() == 200 || response.statusCode() == 201;

        } catch (IOException | InterruptedException e) {

            e.printStackTrace();

            return false;
        }
    }

    public DeleteImageResponse deleteImage(Long productId, String imageUrl) {

        try {
            String json = gson.toJson(new DeleteImageRequest(imageUrl));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/" + productId + "/images"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .method("DELETE", HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            DeleteImageResponse deleteImageResponse = gson.fromJson(response.body() , DeleteImageResponse.class);

            if(response.statusCode() == 200 || response.statusCode() ==201){
                deleteImageResponse.setStatus(200);
                deleteImageResponse.setMessage("Successful");
                return deleteImageResponse;
            }else {
                return deleteImageResponse;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            DeleteImageResponse deleteImageResponse = new DeleteImageResponse();
            deleteImageResponse.setMessage("Error in connection");
            deleteImageResponse.setStatus(403);
            return deleteImageResponse;

        }
    }



}
