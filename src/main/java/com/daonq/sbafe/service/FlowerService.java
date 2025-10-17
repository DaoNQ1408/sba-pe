package com.daonq.sbafe.service;

import com.daonq.sbafe.dto.request.FlowerRequest;
import com.daonq.sbafe.dto.response.FlowerResponse;
import com.daonq.sbafe.entity.Flower;
import com.daonq.sbafe.entity.FlowerFamily;
import com.daonq.sbafe.enums.WateringNeeds;
import com.daonq.sbafe.repository.FlowerFamilyRepository;
import com.daonq.sbafe.repository.FlowerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FlowerService {
    private final FlowerRepository flowerRepository;
    private final FlowerFamilyRepository flowerFamilyRepository;

    public FlowerResponse createFlower(FlowerRequest request) {
        FlowerFamily family = flowerFamilyRepository.findById(request.getFamilyID())
                .orElseThrow(() -> new EntityNotFoundException("FlowerFamily not found with id: " + request.getFamilyID()));

        Flower flower = Flower.builder()
                .commonName(request.getCommonName())
                .scientificName(request.getScientificName())
                .flowerFamily(family)
                .color(request.getColor())
                .bloomSeason(request.getBloomSeason())
                .wateringNeeds(WateringNeeds.valueOf(request.getWateringNeeds()))
                .medicinalUses(request.getMedicinalUses())
                .build();

        Flower savedFlower = flowerRepository.save(flower);
        return mapToFlowerResponse(savedFlower);
    }

    public List<FlowerResponse> getAllFlowers() {
        return flowerRepository.findAll().stream()
                .map(this::mapToFlowerResponse)
                .collect(Collectors.toList());
    }

    public FlowerResponse updateFlower(Integer id, FlowerRequest request) {
        Flower existingFlower = flowerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Flower not found with id: " + id));
        FlowerFamily family = flowerFamilyRepository.findById(request.getFamilyID())
                .orElseThrow(() -> new EntityNotFoundException("FlowerFamily not found with id: " + request.getFamilyID()));

        existingFlower.setCommonName(request.getCommonName());
        existingFlower.setScientificName(request.getScientificName());
        existingFlower.setFlowerFamily(family);
        existingFlower.setColor(request.getColor());
        existingFlower.setBloomSeason(request.getBloomSeason());
        existingFlower.setWateringNeeds(WateringNeeds.valueOf(request.getWateringNeeds()));
        existingFlower.setMedicinalUses(request.getMedicinalUses());

        Flower updatedFlower = flowerRepository.save(existingFlower);
        return mapToFlowerResponse(updatedFlower);
    }

    public void deleteFlower(Integer id) {
        if (!flowerRepository.existsById(id)) {
            throw new EntityNotFoundException("Flower not found with id: " + id);
        }
        flowerRepository.deleteById(id);
    }

    public List<FlowerResponse> searchFlowers(String commonName, String wateringNeeds) {
        WateringNeeds needs = WateringNeeds.valueOf(wateringNeeds);
        return flowerRepository.findByCommonNameContainingIgnoreCaseAndWateringNeeds(commonName, needs).stream()
                .map(this::mapToFlowerResponse)
                .collect(Collectors.toList());
    }

    private FlowerResponse mapToFlowerResponse(Flower flower) {
        return FlowerResponse.builder()
                .flowerID(flower.getFlowerID())
                .commonName(flower.getCommonName())
                .scientificName(flower.getScientificName())
                .familyName(flower.getFlowerFamily().getFamilyName())
                .color(flower.getColor())
                .bloomSeason(flower.getBloomSeason())
                .wateringNeeds(flower.getWateringNeeds().name())
                .medicinalUses(flower.getMedicinalUses())
                .build();
    }
}
