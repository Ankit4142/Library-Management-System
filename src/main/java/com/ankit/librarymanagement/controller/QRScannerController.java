package com.ankit.librarymanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class QRScannerController {

    @GetMapping("/qr-scanner")
    public String showQRScanner() {
        return "qr-scanner";
    }
}