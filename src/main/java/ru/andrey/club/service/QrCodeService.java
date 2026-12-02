package ru.andrey.club.service;

import ru.andrey.club.dto.QrCodeDto;

import java.util.List;
import java.util.UUID;

public interface QrCodeService {
    QrCodeDto createQrCode(UUID participantId);

    QrCodeDto updateQrCode(UUID id, QrCodeDto request);

    List<QrCodeDto> getAllQrCodes();

    QrCodeDto getQrCodeById(UUID id);

    void deleteQrCode(UUID id);
}