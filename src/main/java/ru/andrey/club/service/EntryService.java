package ru.andrey.club.service;

import ru.andrey.club.dto.EntryResponseDto;
import java.util.UUID;

public interface EntryService {
    EntryResponseDto enterClub(UUID qrCodeId);
}