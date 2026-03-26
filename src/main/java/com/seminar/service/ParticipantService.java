package com.seminar.service;

import com.seminar.exception.DuplicateEntryException;
import com.seminar.exception.ResourceNotFoundException;
import com.seminar.exception.SeminarFullException;
import com.seminar.model.Participant;
import com.seminar.model.Seminar;
import com.seminar.repository.ParticipantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final SeminarService seminarService;

    public List<Participant> getParticipantsBySeminar(Long seminarId) {
        seminarService.getSeminarById(seminarId);
        return participantRepository.findBySeminarId(seminarId);
    }

    public Participant registerParticipant(Long seminarId, Participant participant) {
        Seminar seminar = seminarService.getSeminarById(seminarId);

        // Check if seminar is full
        long currentCount = participantRepository.countBySeminarId(seminarId);
        if (currentCount >= seminar.getCapacity()) {
            throw new SeminarFullException("Seminar is full! Capacity: " + seminar.getCapacity());
        }

        // Check duplicate registration
        if (participantRepository.existsByEmailAndSeminarId(participant.getEmail(), seminarId)) {
            throw new DuplicateEntryException("Participant with email " + participant.getEmail() + " is already registered!");
        }

        participant.setSeminar(seminar);
        return participantRepository.save(participant);
    }

    public void removeParticipant(Long participantId) {
        if (!participantRepository.existsById(participantId)) {
            throw new ResourceNotFoundException("Participant not found with id: " + participantId);
        }
        participantRepository.deleteById(participantId);
    }

    public long getParticipantCount(Long seminarId) {
        return participantRepository.countBySeminarId(seminarId);
    }
}
