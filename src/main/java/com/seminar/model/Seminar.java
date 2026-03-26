package com.seminar.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "seminars")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seminar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be empty")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Topic cannot be empty")
    private String topic;

    @NotNull(message = "Date cannot be null")
    private LocalDate seminarDate;

    @NotBlank(message = "Venue cannot be empty")
    private String venue;

    @Min(value = 1, message = "Capacity must be at least 1")
    private int capacity;

    @JsonIgnore
    @OneToMany(mappedBy = "seminar", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Participant> participants;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
        name = "seminar_speakers",
        joinColumns = @JoinColumn(name = "seminar_id"),
        inverseJoinColumns = @JoinColumn(name = "speaker_id")
    )
    private List<Speaker> speakers;
}
