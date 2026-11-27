package ru.andrey.club.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "qr_codes")
public class QrCode {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "participant_id", nullable = false)
    private Participant participant;

    public QrCode() {
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    public Participant getParticipant() { return participant; }
    public void setParticipant(Participant participant) { this.participant = participant; }
}