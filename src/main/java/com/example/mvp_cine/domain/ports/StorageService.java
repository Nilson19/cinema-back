package com.example.mvp_cine.domain.ports;

import org.springframework.web.multipart.MultipartFile;

public interface StorageService {
    String uploadImage(MultipartFile file, String filePath);
    String getSignedUrl(String filePath, int expiresInSeconds);
}