package com.seminar.service;

import com.seminar.exception.DuplicateEntryException;
import com.seminar.exception.ResourceNotFoundException;
import com.seminar.model.Speaker;
import com.seminar.repository.SpeakerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SpeakerService {

    private final SpeakerRepository speakerRepository;

    public List<Speaker> getAllSpeakers() {
        return speakerRepository.findAll();
    }

    public Speaker getSpeakerById(Long id) {
        return speakerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Speaker not found with id: " + id));
    }

    public Speaker createSpeaker(Speaker speaker) {
        if (speakerRepository.existsByEmail(speaker.getEmail())) {
            throw new DuplicateEntryException("Speaker with email " + speaker.getEmail() + " already exists!");
        }
        return speakerRepository.save(speaker);
    }

    public Speaker updateSpeaker(Long id, Speaker updatedSpeaker) {
        Speaker existing = getSpeakerById(id);
        existing.setName(updatedSpeaker.getName());
        existing.setExpertise(updatedSpeaker.getExpertise());
        existing.setPhone(updatedSpeaker.getPhone());
        return speakerRepository.save(existing);
    }

    public void deleteSpeaker(Long id) {
        getSpeakerById(id);
        speakerRepository.deleteById(id);
    }
}
