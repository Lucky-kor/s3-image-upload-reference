package com.codeit.dockerpractice.controller;

import com.codeit.dockerpractice.dto.FileResponseDto;
import com.codeit.dockerpractice.service.S3UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

import java.net.URI;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class S3UploadController {

    private final S3UploadService s3;

    @PostMapping("/upload")
    public ResponseEntity<Void> upload(@RequestParam("file") MultipartFile file) {
        String url = s3.store(file);
        return ResponseEntity.created(URI.create(url)).build();
    }
}