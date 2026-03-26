package com.seminar.controller;

import com.seminar.model.Seminar;
import com.seminar.service.SeminarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/seminars")
@RequiredArgsConstructor
@Tag(name = "Seminar", description = "Seminar management APIs")
public class SeminarController {

    private final SeminarService seminarService;

    @GetMapping
    @Operation(summary = "Get all seminars")
    public ResponseEntity<List<Seminar>> getAllSeminars() {
        return ResponseEntity.ok(seminarService.getAllSeminars());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get seminar by ID")
    public ResponseEntity<Seminar> getSeminarById(@PathVariable Long id) {
        return ResponseEntity.ok(seminarService.getSeminarById(id));
    }

    @PostMapping
    @Operation(summary = "Create new seminar")
    public ResponseEntity<Seminar> createSeminar(@Valid @RequestBody Seminar seminar) {
        return new ResponseEntity<>(seminarService.createSeminar(seminar), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update existing seminar")
    public ResponseEntity<Seminar> updateSeminar(@PathVariable Long id, @Valid @RequestBody Seminar seminar) {
        return ResponseEntity.ok(seminarService.updateSeminar(id, seminar));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete seminar")
    public ResponseEntity<String> deleteSeminar(@PathVariable Long id) {
        seminarService.deleteSeminar(id);
        return ResponseEntity.ok("Seminar deleted successfully!");
    }

    @GetMapping("/search")
    @Operation(summary = "Search seminars by title")
    public ResponseEntity<List<Seminar>> searchByTitle(@RequestParam String title) {
        return ResponseEntity.ok(seminarService.searchByTitle(title));
    }

    @GetMapping("/upcoming")
    @Operation(summary = "Get upcoming seminars")
    public ResponseEntity<List<Seminar>> getUpcomingSeminars() {
        return ResponseEntity.ok(seminarService.getUpcomingSeminars());
    }
}
