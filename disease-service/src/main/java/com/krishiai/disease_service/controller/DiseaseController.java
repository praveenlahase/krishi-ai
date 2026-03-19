package com.krishiai.disease_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krishiai.disease_service.dto.DiseaseRequest;
import com.krishiai.disease_service.model.DiseasePrediction;
import com.krishiai.disease_service.service.DiseaseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/disease")
@RequiredArgsConstructor
public class DiseaseController {

 private final DiseaseService service;

 @PostMapping("/predict")
 public DiseasePrediction predict(
        @RequestBody DiseaseRequest req){

  return service.predict(req);
 }
}
