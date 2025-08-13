package com.example.mvp_cine.infrastructure.storage;

import com.amazonaws.services.s3.AmazonS3;
import com.example.mvp_cine.domain.ports.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class S3Service implements StorageService {

    private final AmazonS3 s3Client;

    @Value("${aws.s3.bucket}")
    private String awsS3Bucket;

    public String uploadImage(MultipartFile multipartFile, String filePath) {
        File file = convertMultipartToFile(multipartFile);
        try {
            s3Client.putObject(awsS3Bucket, filePath, file);
            return filePath;
        } catch (Exception e) {
            throw new RuntimeException("Error subiendo imagen a Supabase S3", e);
        } finally {
            if (file.exists()) {
                file.delete();
            }
        }
    }

    @Cacheable(value = "signedUrls", key = "#filePath")
    public String getSignedUrl(String filePath, int expiresInSeconds) {
        Date expiration = new Date(System.currentTimeMillis() + (expiresInSeconds * 1000L));
        return s3Client.generatePresignedUrl(awsS3Bucket, filePath, expiration).toString();
    }

    private File convertMultipartToFile(MultipartFile multipartFile) {
        try {
            File convFile = File.createTempFile("upload-", multipartFile.getOriginalFilename());
            try (FileOutputStream fos = new FileOutputStream(convFile)) {
                fos.write(multipartFile.getBytes());
            }
            return convFile;
        } catch (IOException e) {
            throw new RuntimeException("Error convirtiendo MultipartFile a File", e);
        }
    }
}
