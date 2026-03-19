package com.krishiai.disease_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishiai.disease_service.model.DiseasePrediction;

public interface DiseaseRepository extends JpaRepository<DiseasePrediction,Long> {
}
