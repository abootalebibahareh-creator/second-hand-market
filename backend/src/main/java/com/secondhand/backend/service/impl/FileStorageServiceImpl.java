package com.secondhand.backend.service.impl;

import com.secondhand.backend.service.FileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final Path uploadDirectory = Paths.get("uploads/products");

    @Override
    public String saveFile(MultipartFile file) throws IOException {

        //ساخت پوشه اگر وجود نداشته اشد
        Files.createDirectories(uploadDirectory);

        String originalFileName = file.getOriginalFilename();

        //انتاهای فایل
        String extension = "";

        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }

        //اسم یکتا برای فایل درست می کنه
        String fileName = UUID.randomUUID() + extension;
        Path filePath = uploadDirectory.resolve(fileName);

        // اون عکس ذخیره میشه
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING );// پارامتر سوم : اگر اون فایل وجود نداشت اون رو جایگزین کن

        //اسم فایل جدید برگردانده می شود
        return fileName;
    }
}
