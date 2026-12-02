package ru.andrey.club.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.andrey.club.entity.Participant;

import java.util.UUID;

public interface ParticipantRepository extends JpaRepository<Participant, UUID> {
}
