package ru.andrey.club.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.andrey.club.entity.QrCode;
import ru.andrey.club.entity.Participant;
import java.util.List;

import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, UUID> {

    List<QrCode> findAllByParticipantAndActiveTrue(Participant participant);
}