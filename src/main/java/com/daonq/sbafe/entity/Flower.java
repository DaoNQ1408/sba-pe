package com.daonq.sbafe.entity;

import com.daonq.sbafe.enums.WateringNeeds;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Flowers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Flower {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer flowerID;

    @Column(length = 150)
    private String commonName;

    @Column(length = 100)
    private String scientificName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "familyID")
    private FlowerFamily flowerFamily;

    @Column(length = 20)
    private String color;

    @Column(length = 100)
    private String bloomSeason;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private WateringNeeds wateringNeeds;

    @Column(length = 120)
    private String medicinalUses;
}
