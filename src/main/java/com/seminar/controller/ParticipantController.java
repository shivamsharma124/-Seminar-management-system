package com.seminar.controller;

import com.seminar.model.Participant;
import com.seminar.service.ParticipantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/seminars/{seminarId}/participants")
@RequiredArgsConstructor
@Tag(name = "Participant", description = "Participant registration APIs")
public class ParticipantController {

    private final ParticipantService participantService;

    @GetMapping
    @Operation(summary = "Get all participants of a seminar")
    public ResponseEntity<List<Participant>> getParticipants(@PathVariable Long seminarId) {
        return ResponseEntity.ok(participantService.getParticipantsBySeminar(seminarId));
    }

    @PostMapping
    @Operation(summary = "Register participant in seminar")
    public ResponseEntity<Participant> registerParticipant(
            @PathVariable Long seminarId,
            @Valid @RequestBody Participant participant) {
        return new ResponseEntity<>(participantService.registerParticipant(seminarId, participant), HttpStatus.CREATED);
    }

    @DeleteMapping("/{participantId}")
    @Operation(summary = "Remove participant from seminar")
    public ResponseEntity<String> removeParticipant(@PathVariable Long seminarId, @PathVariable Long participantId) {
        participantService.removeParticipant(participantId);
        return ResponseEntity.ok("Participant removed successfully!");
    }

    @GetMapping("/count")
    @Operation(summary = "Get participant count for a seminar")
    public ResponseEntity<Long> getParticipantCount(@PathVariable Long seminarId) {
        return ResponseEntity.ok(participantService.getParticipantCount(seminarId));
    }
}
