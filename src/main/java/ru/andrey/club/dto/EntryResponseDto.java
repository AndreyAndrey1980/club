package ru.andrey.club.dto;

import java.util.UUID;

public record EntryResponseDto(
        String message,
        String firstName,
        String lastName,
        UUID participantId
) {}