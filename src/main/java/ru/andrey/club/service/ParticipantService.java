package ru.andrey.club.service;

import ru.andrey.club.dto.ParticipantRequestDto;
import ru.andrey.club.dto.ParticipantResponseDto;

import java.util.List;
import java.util.UUID;

public interface ParticipantService {
    ParticipantResponseDto createParticipant(ParticipantRequestDto request);

    List<ParticipantResponseDto> getAllParticipants();

    ParticipantResponseDto getParticipantById(UUID id);

    ParticipantResponseDto updateParticipant(UUID id, ParticipantRequestDto request);

    void deleteParticipant(UUID id);
}