package ru.andrey.club.service;

import org.springframework.stereotype.Service;
import ru.andrey.club.dto.EntryResponseDto;
import ru.andrey.club.entity.Participant;
import ru.andrey.club.entity.QrCode;
import ru.andrey.club.repository.ParticipantRepository;
import ru.andrey.club.repository.QrCodeRepository;

import java.util.UUID;

@Service
public class EntryService {

    private final ParticipantRepository participantRepository;
    private final QrCodeRepository qrCodeRepository;

    public EntryService(ParticipantRepository participantRepository, QrCodeRepository qrCodeRepository) {
        this.participantRepository = participantRepository;
        this.qrCodeRepository = qrCodeRepository;
    }

    public EntryResponseDto enterClub(UUID qrCodeId) {
        QrCode qrCode = qrCodeRepository.findById(qrCodeId)
                .orElseThrow(() -> new RuntimeException("QR-код не найден"));

        if (!qrCode.isActive()) {
            throw new RuntimeException("QR-код уже использован");
        }

        Participant participant = qrCode.getParticipant();

        qrCode.setActive(false);
        qrCodeRepository.save(qrCode);

        QrCode newQrCode = new QrCode();
        newQrCode.setActive(true);
        newQrCode.setParticipant(participant);
        QrCode savedNewQrCode = qrCodeRepository.save(newQrCode);

        return new EntryResponseDto(
                "Вход разрешен",
                participant.getFirstName(),
                participant.getLastName(),
                savedNewQrCode.getId()
        );
    }
}
