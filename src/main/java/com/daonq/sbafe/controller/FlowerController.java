package com.daonq.sbafe.controller;

import com.daonq.sbafe.dto.request.FlowerRequest;
import com.daonq.sbafe.dto.response.FlowerResponse;
import com.daonq.sbafe.service.FlowerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flowers")
@RequiredArgsConstructor
public class FlowerController {
    private final FlowerService flowerService;

    @PostMapping
    public ResponseEntity<FlowerResponse> createFlower(@Valid @RequestBody FlowerRequest request) {
        FlowerResponse response = flowerService.createFlower(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FlowerResponse>> getAllFlowers() {
        return ResponseEntity.ok(flowerService.getAllFlowers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlowerResponse> updateFlower(@PathVariable Integer id, @Valid @RequestBody FlowerRequest request) {
        return ResponseEntity.ok(flowerService.updateFlower(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlower(@PathVariable Integer id) {
        flowerService.deleteFlower(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<FlowerResponse>> searchFlowers(
            @RequestParam String commonName,
            @RequestParam String wateringNeeds) {
        return ResponseEntity.ok(flowerService.searchFlowers(commonName, wateringNeeds));
    }
}
