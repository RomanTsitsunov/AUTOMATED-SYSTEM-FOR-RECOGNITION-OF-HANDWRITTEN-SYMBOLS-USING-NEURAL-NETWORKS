package com.example.server;

import org.springframework.web.multipart.MultipartFile;

public class DataDto {
    private MultipartFile logo;

    public MultipartFile getLogo() {
        return logo;
    }
}
