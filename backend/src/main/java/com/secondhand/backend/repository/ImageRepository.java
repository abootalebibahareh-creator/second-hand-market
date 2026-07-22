package com.secondhand.backend.repository;

import com.secondhand.backend.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ImageRepository extends JpaRepository<Image , Long> {
    Optional<Image> findByFileName(String fileName);
}
