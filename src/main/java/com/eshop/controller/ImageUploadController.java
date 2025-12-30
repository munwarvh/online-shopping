package com.eshop.controller;

import com.eshop.service.ImageService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/files/image")
public class ImageUploadController {

    private final ImageService imageService;

    public ImageUploadController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping
    public ResponseEntity<UUID> upload(@RequestParam("file") MultipartFile file) {
        UUID imageId = imageService.upload(file);
        return ResponseEntity.ok(imageId);
    }

    @PostMapping("/base64")
    public ResponseEntity<List<UUID>> uploadFiles(@RequestBody List<String> images) {
        List<UUID> uuids = imageService.uploadBase64Images(images);
        return ResponseEntity.ok(uuids);
    }

    @GetMapping(value = "/{id}", produces = MediaType.IMAGE_PNG_VALUE)
    public void downloadPhoto(@PathVariable UUID id,
                              HttpServletResponse response) {
        imageService.downloadImage(id, response);
        response.setContentType(MediaType.IMAGE_PNG_VALUE);
    }
}