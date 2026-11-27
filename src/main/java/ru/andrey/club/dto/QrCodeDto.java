package ru.andrey.club.dto;

import java.util.UUID;

public record QrCodeDto(
        UUID id,
        boolean isActive,
        UUID participantId
) {}
