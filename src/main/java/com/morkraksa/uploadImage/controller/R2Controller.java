package com.morkraksa.uploadImage.controller;

import com.morkraksa.uploadImage.properties.R2Properties;
import com.morkraksa.uploadImage.service.R2StorageService;
import com.morkraksa.uploadImage.service.R2StorageService1;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/media")
@RequiredArgsConstructor
public class R2Controller {

    private final R2StorageService1 r2Service;
    private final R2Properties properties;


    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String uploadFile(@RequestPart("file") MultipartFile file) throws IOException {
        String key = file.getOriginalFilename();
        return r2Service.uploadFile(key, file.getInputStream(), file.getSize());

    }
}
