package ru.andrey.club.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.andrey.club.dto.ParticipantRequestDto;
import ru.andrey.club.dto.ParticipantResponseDto;
import ru.andrey.club.service.ParticipantService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private final ParticipantService participantService;

    public ParticipantController(ParticipantService participantService)  {
        this.participantService = participantService;
    }

    @PostMapping
    public ResponseEntity<ParticipantResponseDto> createParticipant(
            @RequestBody ParticipantRequestDto request
    ) {
        ParticipantResponseDto created = participantService.createParticipant(request);

        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<ParticipantResponseDto>> getAllParticipants() {
        return ResponseEntity.ok(participantService.getAllParticipants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipantResponseDto> getParticipantById(@PathVariable UUID id) {
        return ResponseEntity.ok(participantService.getParticipantById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParticipant(@PathVariable UUID id) {
        participantService.deleteParticipant(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParticipantResponseDto> updateParticipant(
            @PathVariable UUID id,
            @RequestBody ParticipantRequestDto request
    ) {
        ParticipantResponseDto updated = participantService.updateParticipant(id, request);

        return ResponseEntity.ok(updated);
    }
}
