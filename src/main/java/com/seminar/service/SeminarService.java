package com.seminar.service;

import com.seminar.exception.ResourceNotFoundException;
import com.seminar.model.Seminar;
import com.seminar.repository.SeminarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeminarService {

    private final SeminarRepository seminarRepository;

    public List<Seminar> getAllSeminars() {
        return seminarRepository.findAll();
    }

    public Seminar getSeminarById(Long id) {
        return seminarRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Seminar not found with id: " + id));
    }

    public Seminar createSeminar(Seminar seminar) {
        return seminarRepository.save(seminar);
    }

    public Seminar updateSeminar(Long id, Seminar updatedSeminar) {
        Seminar existing = getSeminarById(id);
        existing.setTitle(updatedSeminar.getTitle());
        existing.setTopic(updatedSeminar.getTopic());
        existing.setSeminarDate(updatedSeminar.getSeminarDate());
        existing.setVenue(updatedSeminar.getVenue());
        existing.setCapacity(updatedSeminar.getCapacity());
        return seminarRepository.save(existing);
    }

    public void deleteSeminar(Long id) {
        getSeminarById(id);
        seminarRepository.deleteById(id);
    }

    public List<Seminar> searchByTitle(String title) {
        return seminarRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Seminar> getUpcomingSeminars() {
        return seminarRepository.findBySeminarDateAfter(LocalDate.now());
    }
}
