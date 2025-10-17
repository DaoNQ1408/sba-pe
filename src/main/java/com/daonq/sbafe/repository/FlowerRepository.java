package com.daonq.sbafe.repository;

import com.daonq.sbafe.entity.Flower;
import com.daonq.sbafe.enums.WateringNeeds;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlowerRepository extends JpaRepository<Flower, Integer> {
    List<Flower> findByCommonNameContainingIgnoreCaseAndWateringNeeds(String commonName, WateringNeeds wateringNeeds);
}