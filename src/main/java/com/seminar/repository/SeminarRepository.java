package com.seminar.repository;

import com.seminar.model.Seminar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface SeminarRepository extends JpaRepository<Seminar, Long> {
    List<Seminar> findByTitleContainingIgnoreCase(String title);
    List<Seminar> findBySeminarDateAfter(LocalDate date);
}
