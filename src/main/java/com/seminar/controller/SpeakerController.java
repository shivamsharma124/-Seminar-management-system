package com.seminar.controller;

import com.seminar.model.Speaker;
import com.seminar.service.SpeakerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/speakers")
@RequiredArgsConstructor
@Tag(name = "Speaker", description = "Speaker management APIs")
public class SpeakerController {

    private final SpeakerService speakerService;

    @GetMapping
    @Operation(summary = "Get all speakers")
    public ResponseEntity<List<Speaker>> getAllSpeakers() {
        return ResponseEntity.ok(speakerService.getAllSpeakers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get speaker by ID")
    public ResponseEntity<Speaker> getSpeakerById(@PathVariable Long id) {
        return ResponseEntity.ok(speakerService.getSpeakerById(id));
    }

    @PostMapping
    @Operation(summary = "Add new speaker")
    public ResponseEntity<Speaker> createSpeaker(@Valid @RequestBody Speaker speaker) {
        return new ResponseEntity<>(speakerService.createSpeaker(speaker), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update speaker")
    public ResponseEntity<Speaker> updateSpeaker(@PathVariable Long id, @Valid @RequestBody Speaker speaker) {
        return ResponseEntity.ok(speakerService.updateSpeaker(id, speaker));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete speaker")
    public ResponseEntity<String> deleteSpeaker(@PathVariable Long id) {
        speakerService.deleteSpeaker(id);
        return ResponseEntity.ok("Speaker deleted successfully!");
    }
}
