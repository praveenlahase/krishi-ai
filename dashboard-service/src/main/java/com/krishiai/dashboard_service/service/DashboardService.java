package com.krishiai.dashboard_service.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.krishiai.dashboard_service.client.*;
import com.krishiai.dashboard_service.dto.*;

@Service
@RequiredArgsConstructor
public class DashboardService {

 private final SatelliteClient satellite;
 private final DiseaseClient disease;
 private final MarketClient market;

 public DashboardResponse getInsights(DashboardRequest req){

  SatelliteResponse sat = satellite.analyze(req.getSatellite());
  DiseaseResponse dis = disease.predict(req.getDisease());
  MarketResponse mar = market.predict(req.getMarket());

  DashboardResponse res = new DashboardResponse();
  res.setFieldHealthScore(sat.getFieldHealthScore());
  res.setPredictedDisease(dis.getPredictedDisease());
  res.setAdvisory(dis.getAdvisory());
  res.setExpectedPrice(mar.getPredictedPrice());

  return res;
 }
}