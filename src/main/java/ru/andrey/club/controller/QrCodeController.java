package ru.andrey.club.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.andrey.club.dto.QrCodeDto;
import ru.andrey.club.service.QrCodeService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/qrcodes")
public class QrCodeController {

    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @PostMapping("/{participantId}")
    public ResponseEntity<QrCodeDto> createQrCode(@PathVariable UUID participantId) {
        QrCodeDto qrCode = qrCodeService.createQrCode(participantId);
        return ResponseEntity.ok(qrCode);
    }

    @GetMapping
    public ResponseEntity<List<QrCodeDto>> getAllQrCodes() {
        return ResponseEntity.ok(qrCodeService.getAllQrCodes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QrCodeDto> getQrCodeById(@PathVariable UUID id) {
        return ResponseEntity.ok(qrCodeService.getQrCodeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QrCodeDto> updateQrCode(
            @PathVariable UUID id,
            @RequestBody QrCodeDto request
    ) {
        QrCodeDto updatedQrCode = qrCodeService.updateQrCode(id, request);
        return ResponseEntity.ok(updatedQrCode);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQrCode(@PathVariable UUID id) {
        qrCodeService.deleteQrCode(id);
        return ResponseEntity.noContent().build();
    }
}