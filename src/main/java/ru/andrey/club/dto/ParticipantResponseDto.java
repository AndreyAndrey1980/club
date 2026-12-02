package ru.andrey.club.dto;

import java.util.UUID;

public record ParticipantResponseDto(
        UUID id,
        String firstName,
        String lastName
) {}
