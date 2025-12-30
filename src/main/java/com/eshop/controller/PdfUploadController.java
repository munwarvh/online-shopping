package com.eshop.controller;

import com.eshop.dto.FileDto;
import com.eshop.service.FilePdfService;


import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/files/pdf")
public class PdfUploadController {

    private final FilePdfService filePdfService;

    public PdfUploadController(FilePdfService filePdfService) {
        this.filePdfService = filePdfService;
    }

    @GetMapping
    public ResponseEntity<List<FileDto>> getAllPdfs(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(filePdfService.getAllPdfs(page, size));
    }

    @GetMapping(value = "/{id}", produces = "application/pdf")
    public void downloadPdf(@PathVariable UUID id,
                            HttpServletResponse response) {
        filePdfService.download(id, response);
        response.setContentType("application/pdf");
    }

    @PostMapping
    public ResponseEntity<UUID> upload(@RequestParam("file") MultipartFile file) {
        UUID pdf = filePdfService.upload(file);
        return ResponseEntity.ok(pdf);
    }
}