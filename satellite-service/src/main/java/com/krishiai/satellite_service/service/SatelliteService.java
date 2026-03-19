package com.krishiai.satellite_service.service;

import org.springframework.stereotype.Service;

import com.krishiai.satellite_service.dto.SatelliteRequest;
import com.krishiai.satellite_service.model.SatelliteData;
import com.krishiai.satellite_service.repository.SatelliteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SatelliteService {

 private final SatelliteRepository repo;

 public SatelliteData analyze(SatelliteRequest req){

  double score =
   (req.getNdvi()*0.4) +
   (req.getSoilMoisture()*0.3) -
   (req.getTemperature()*0.1) +
   (req.getRainfallForecast()*0.2);

  SatelliteData data = new SatelliteData();
  data.setFarmId(req.getFarmId());
  data.setNdvi(req.getNdvi());
  data.setSoilMoisture(req.getSoilMoisture());
  data.setTemperature(req.getTemperature());
  data.setRainfallForecast(req.getRainfallForecast());
  data.setFieldHealthScore(score);

  return repo.save(data);
 }
}