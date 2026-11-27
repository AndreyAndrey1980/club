package ru.andrey.club.dto;

import java.util.UUID;

public record ParticipantDto(
        UUID id,
        String firstName,
        String lastName
) {}
