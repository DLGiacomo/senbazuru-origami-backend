package com.senbazuru_origami.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Definisco la classe OrigamiTutorialStep come entità embeddable
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrigamiTutorialStep {

    @Column(name = "image_url")
    private String imageUrl;

    @Column
    private String description;
}
