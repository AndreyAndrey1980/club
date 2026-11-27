package ru.andrey.club.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.andrey.club.entity.QrCode;

import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, UUID> {
}