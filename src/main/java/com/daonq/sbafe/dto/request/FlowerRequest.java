package com.daonq.sbafe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlowerRequest {
    @NotBlank(message = "Common name is required")
    @Size(min = 4, message = "Common name must be greater than 3 characters")
    private String commonName;

    @NotBlank(message = "Scientific name is required")
    private String scientificName;

    private Integer familyID;

    @NotBlank(message = "Color is required")
    private String color;

    @NotBlank(message = "Bloom season is required")
    private String bloomSeason;

    @NotBlank(message = "Watering needs are required")
    private String wateringNeeds;

    @NotBlank(message = "Medicinal uses are required")
    @Size(min = 5, max = 120, message = "Medicinal uses must be between 5 and 120 characters")
    private String medicinalUses;
}