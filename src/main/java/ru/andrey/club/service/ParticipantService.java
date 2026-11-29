package ru.andrey.club.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.andrey.club.dto.ParticipantDto;
import ru.andrey.club.entity.Participant;
import ru.andrey.club.repository.ParticipantRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ParticipantService {

    private final ParticipantRepository participantRepository;

    public ParticipantService(ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    public ParticipantDto createParticipant(String firstName, String lastName) {
        Participant participant = new Participant();
        participant.setFirstName(firstName);
        participant.setLastName(lastName);

        Participant saved = participantRepository.save(participant);

        return toDto(saved);
    }

    public List<ParticipantDto> getAllParticipants() {
        return participantRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ParticipantDto getParticipantById(UUID id) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Participant not found"
                ));

        return toDto(participant);
    }

    public void deleteParticipant(UUID id) {
        participantRepository.deleteById(id);
    }

    public ParticipantDto updateParticipant(UUID id, String firstName, String lastName) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Participant not found"
                ));

        participant.setFirstName(firstName);
        participant.setLastName(lastName);

        Participant updated = participantRepository.save(participant);

        return toDto(updated);
    }

    private ParticipantDto toDto(Participant participant) {
        return new ParticipantDto(
                participant.getId(),
                participant.getFirstName(),
                participant.getLastName()
        );
    }
}