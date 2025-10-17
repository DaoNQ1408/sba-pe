package com.daonq.sbafe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FlowerResponse {
    private Integer flowerID;
    private String commonName;
    private String scientificName;
    private String familyName; // Combined data
    private String color;
    private String bloomSeason;
    private String wateringNeeds;
    private String medicinalUses;
}
