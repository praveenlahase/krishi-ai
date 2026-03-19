package com.krishiai.disease_service.service;

import org.springframework.stereotype.Service;

import com.krishiai.disease_service.ai.DiseaseModelService;
import com.krishiai.disease_service.dto.DiseaseRequest;
import com.krishiai.disease_service.model.DiseasePrediction;
import com.krishiai.disease_service.repository.DiseaseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DiseaseService {

 private final DiseaseModelService ai;
 private final DiseaseRepository repo;
 private final AdvisoryService advisory;

 public DiseasePrediction predict(DiseaseRequest req){

  String disease =
   ai.predict(req.getSpotPercent(),
              req.getColorIndex(),
              req.getMoistureLevel());

  String advice = advisory.getAdvice(disease);

  DiseasePrediction p = new DiseasePrediction();
  p.setCrop(req.getCrop());
  p.setSpotPercent(req.getSpotPercent());
  p.setColorIndex(req.getColorIndex());
  p.setMoistureLevel(req.getMoistureLevel());
  p.setPredictedDisease(disease);
  p.setAdvisory(advice);

  return repo.save(p);
 }
}