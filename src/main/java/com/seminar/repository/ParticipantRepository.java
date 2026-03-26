package com.seminar.repository;

import com.seminar.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    List<Participant> findBySeminarId(Long seminarId);
    boolean existsByEmailAndSeminarId(String email, Long seminarId);
    long countBySeminarId(Long seminarId);
}
