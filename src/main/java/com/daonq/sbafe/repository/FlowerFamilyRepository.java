package com.daonq.sbafe.repository;

import com.daonq.sbafe.entity.FlowerFamily;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlowerFamilyRepository extends JpaRepository<FlowerFamily, Integer> {
}
