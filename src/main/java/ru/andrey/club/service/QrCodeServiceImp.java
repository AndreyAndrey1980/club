package ru.andrey.club.service;

import org.springframework.stereotype.Service;
import ru.andrey.club.dto.QrCodeDto;
import ru.andrey.club.entity.Participant;
import ru.andrey.club.entity.QrCode;
import ru.andrey.club.exception.NotFoundException;
import ru.andrey.club.repository.ParticipantRepository;
import ru.andrey.club.repository.QrCodeRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class QrCodeServiceImp implements QrCodeService  {

    private final ParticipantRepository participantRepository;
    private final QrCodeRepository qrCodeRepository;

    public QrCodeServiceImp(
            ParticipantRepository participantRepository,
            QrCodeRepository qrCodeRepository
    ) {
        this.participantRepository = participantRepository;
        this.qrCodeRepository = qrCodeRepository;
    }

    @Override
    public QrCodeDto createQrCode(UUID participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new NotFoundException("Participant not found"));

        List<QrCode> activeQrCodes =
                qrCodeRepository.findAllByParticipantAndActiveTrue(participant);

        for (QrCode activeQrCode : activeQrCodes) {
            activeQrCode.setActive(false);
        }

        qrCodeRepository.saveAll(activeQrCodes);

        QrCode qrCode = new QrCode();
        qrCode.setActive(true);
        qrCode.setParticipant(participant);

        QrCode saved = qrCodeRepository.save(qrCode);
        return toDto(saved);
    }

    @Override
    public QrCodeDto updateQrCode(UUID id, QrCodeDto request) {
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("QR code not found"));

        Participant participant = participantRepository.findById(request.participantId())
                .orElseThrow(() -> new NotFoundException("Participant not found"));

        if (request.isActive()) {
            List<QrCode> activeQrCodes =
                    qrCodeRepository.findAllByParticipantAndActiveTrue(participant);

            for (QrCode activeQrCode : activeQrCodes) {
                if (!activeQrCode.getId().equals(id)) {
                    activeQrCode.setActive(false);
                }
            }

            qrCodeRepository.saveAll(activeQrCodes);
        }

        qrCode.setActive(request.isActive());
        qrCode.setParticipant(participant);

        QrCode updated = qrCodeRepository.save(qrCode);
        return toDto(updated);
    }

    @Override
    public List<QrCodeDto> getAllQrCodes() {
        return qrCodeRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QrCodeDto getQrCodeById(UUID id) {
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("QR code not found"));

        return toDto(qrCode);
    }

    @Override
    public void deleteQrCode(UUID id) {
        qrCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("QR code not found"));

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