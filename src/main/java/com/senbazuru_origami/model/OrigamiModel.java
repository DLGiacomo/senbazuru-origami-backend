package com.senbazuru_origami.model;

import jakarta.persistence.*;
import lombok.*;

import com.senbazuru_origami.enums.Difficulty;
import com.senbazuru_origami.enums.Status;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "origami_models")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrigamiModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column
    private String title;

    @Column
    private String author;

    @Column
    private String description;

    @Enumerated(EnumType.STRING)
    @Column
    private Difficulty difficulty;

    @Column
    private String category;

    @Enumerated(EnumType.STRING)
    @Column
    @Builder.Default
    private Status status = Status.PENDING;

    // uso @ElementCollection per salvare una lista di oggetti OrigamiTutorialStep
    @ElementCollection
    // creo una tabella separata per gli step del tutorial, con una colonna che fa riferimento all'id dell'origami
    @CollectionTable(name = "origami_steps", joinColumns = @JoinColumn(name = "origami_id"))
    // mantengo l'ordine persistente
    @OrderColumn(name = "step_index")
    @Builder.Default
    private List<OrigamiTutorialStep> steps = new ArrayList<>();

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}