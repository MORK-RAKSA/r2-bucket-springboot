package com.morkraksa.uploadImage.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "cloudflare.r2")
public class R2Properties {
    private String accessKey;
    private String secretKey;
    private String bucketName;
    private String endPoint;
    private String publicUrl;
    private String accountId;
    private String tokenValue;
}
