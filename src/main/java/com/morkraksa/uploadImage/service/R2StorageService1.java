package com.morkraksa.uploadImage.service;

import com.morkraksa.uploadImage.properties.R2Properties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class R2StorageService1 {

    private final S3Client s3Client;
    private final R2Properties properties;

    public String uploadFile(String key, InputStream inputStream, long contentLength) {
        s3Client.putObject(PutObjectRequest.builder()
                        .bucket(properties.getBucketName())
                        .key(key)
                        .build(),
                RequestBody.fromInputStream(inputStream, contentLength)
        );
        return String.format("%s/%s", properties.getPublicUrl(), URLEncoder.encode(key, StandardCharsets.UTF_8));
    }

    public boolean downloadFile(String key) {
        GetObjectResponse response = s3Client.getObject(GetObjectRequest.builder()
                        .bucket(properties.getBucketName())
                        .key(key)
                        .build()
        ).response();
        return response.hasMetadata();
    }

    public void deleteFile(String key) {
        s3Client.deleteObject(DeleteObjectRequest.builder()
                .bucket(properties.getBucketName())
                .key(key)
                .build());
    }
}
