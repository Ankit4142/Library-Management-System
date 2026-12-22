package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.service.QRCodeService;
import com.google.zxing.WriterException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/books")
public class BookQRCodeController {

    private final QRCodeService qrCodeService;

    public BookQRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/{id}/qr")
    public ResponseEntity<byte[]> generateBookQRCode(@PathVariable Long id)
            throws WriterException, IOException {

        String qrData = "BOOK:" + id;

        byte[] qrCode = qrCodeService.generateQRCode(
                qrData, 300, 300
        );

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=book-" + id + "-qr.png"
                )
                .contentType(MediaType.IMAGE_PNG)
                .body(qrCode);
    }
}
