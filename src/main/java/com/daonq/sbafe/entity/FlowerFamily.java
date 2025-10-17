package com.daonq.sbafe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "FlowerFamilies")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlowerFamily {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer familyID;

    @Column(length = 100)
    private String familyName;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer numberOfSpecies;

    @OneToMany(mappedBy = "flowerFamily", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Flower> flowers;
}
