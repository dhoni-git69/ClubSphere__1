package com.clubsphere.controller;

import com.clubsphere.service.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/certificates")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService certificateService;

    @GetMapping(value = "/download/{code}", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> downloadCertificate(@PathVariable String code) {
        return ResponseEntity.ok(certificateService.getCertificateHtml(code));
    }
}
