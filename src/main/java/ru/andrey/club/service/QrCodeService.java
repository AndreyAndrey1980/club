package ru.andrey.club.service;

import org.springframework.stereotype.Service;
import ru.andrey.club.dto.QrCodeDto;
import ru.andrey.club.entity.Participant;
import ru.andrey.club.entity.QrCode;
import ru.andrey.club.repository.ParticipantRepository;
import ru.andrey.club.repository.QrCodeRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class QrCodeService {

    private final ParticipantRepository participantRepository;
    private final QrCodeRepository qrCodeRepository;

    public QrCodeService(ParticipantRepository participantRepository, QrCodeRepository qrCodeRepository) {
        this.participantRepository = participantRepository;
        this.qrCodeRepository = qrCodeRepository;
    }

    public QrCodeDto createQrCode(UUID participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant not found"));

        QrCode qrCode = new QrCode();
        qrCode.setActive(true);
        qrCode.setParticipant(participant);
        QrCode saved = qrCodeRepository.save(qrCode);

        return toDto(saved);
    }

    public List<QrCodeDto> getAllQrCodes() {
        return qrCodeRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public QrCodeDto getQrCodeById(UUID id) {
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("QR code not found"));
        return toDto(qrCode);
    }

    public void deleteQrCode(UUID id) {
        qrCodeRepository.deleteById(id);
    }

    private QrCodeDto toDto(QrCode qrCode) {
        return new QrCodeDto(
                qrCode.getId(),
                qrCode.isActive(),
                qrCode.getParticipant().getId()
        );
    }
}