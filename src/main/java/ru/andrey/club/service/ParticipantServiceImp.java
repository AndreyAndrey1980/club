package ru.andrey.club.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.andrey.club.dto.ParticipantRequestDto;
import ru.andrey.club.dto.ParticipantResponseDto;
import ru.andrey.club.entity.Participant;
import ru.andrey.club.repository.ParticipantRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ParticipantServiceImp implements ParticipantService {

    private final ParticipantRepository participantRepository;

    public ParticipantServiceImp(ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    @Override
    public ParticipantResponseDto createParticipant(ParticipantRequestDto request) {
        Participant participant = new Participant();
        participant.setFirstName(request.firstName());
        participant.setLastName(request.lastName());

        Participant saved = participantRepository.save(participant);

        return toDto(saved);
    }

    @Override
    public List<ParticipantResponseDto> getAllParticipants() {
        return participantRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ParticipantResponseDto getParticipantById(UUID id) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Participant not found"
                ));

        return toDto(participant);
    }

    @Override
    public ParticipantResponseDto updateParticipant(UUID id, ParticipantRequestDto request) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Participant not found"
                ));

        participant.setFirstName(request.firstName());
        participant.setLastName(request.lastName());

        Participant updated = participantRepository.save(participant);

        return toDto(updated);
    }

    @Override
    public void deleteParticipant(UUID id) {
        participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Participant not found"
                ));

        participantRepository.deleteById(id);
    }

    private ParticipantResponseDto toDto(Participant participant) {
        return new ParticipantResponseDto(
                participant.getId(),
                participant.getFirstName(),
                participant.getLastName()
        );
    }
}
