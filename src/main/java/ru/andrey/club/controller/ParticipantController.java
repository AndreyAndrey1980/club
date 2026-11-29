package ru.andrey.club.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.andrey.club.dto.ParticipantDto;
import ru.andrey.club.service.ParticipantService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private final ParticipantService participantService;

    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }

    @PostMapping
    public ResponseEntity<ParticipantDto> createParticipant(@RequestBody ParticipantDto participantDto) {
        ParticipantDto created = participantService.createParticipant(
                participantDto.firstName(),
                participantDto.lastName()
        );

        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<ParticipantDto>> getAllParticipants() {
        return ResponseEntity.ok(participantService.getAllParticipants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipantDto> getParticipantById(@PathVariable UUID id) {
        return ResponseEntity.ok(participantService.getParticipantById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParticipant(@PathVariable UUID id) {
        participantService.deleteParticipant(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParticipantDto> updateParticipant(
            @PathVariable UUID id,
            @RequestBody ParticipantDto participantDto
    ) {
        ParticipantDto updated = participantService.updateParticipant(
                id,
                participantDto.firstName(),
                participantDto.lastName()
        );

        return ResponseEntity.ok(updated);
    }
}