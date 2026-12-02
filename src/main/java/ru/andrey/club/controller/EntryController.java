package ru.andrey.club.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.andrey.club.dto.EntryResponseDto;
import ru.andrey.club.service.EntryService;

import java.util.UUID;

@RestController
@RequestMapping("/api/entry")
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @PostMapping("/{qrCodeId}")
    public ResponseEntity<EntryResponseDto> enterClub(@PathVariable UUID qrCodeId) {
        return ResponseEntity.ok(entryService.enterClub(qrCodeId));
    }
}