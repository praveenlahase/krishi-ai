package com.krishiai.market_service.service;

import org.springframework.stereotype.Service;

import com.krishiai.market_service.ai.PricePredictionAI;
import com.krishiai.market_service.dto.PriceRequest;
import com.krishiai.market_service.model.MarketPrice;
import com.krishiai.market_service.repository.MarketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MarketService {

 private final MarketRepository repo;
 private final PricePredictionAI ai;

 public MarketPrice predict(PriceRequest req){

  double predicted =
   ai.predict(req.getCurrentPrice());

  MarketPrice m = new MarketPrice();
  m.setCrop(req.getCrop());
  m.setDistrict(req.getDistrict());
  m.setCurrentPrice(req.getCurrentPrice());
  m.setPredictedPrice(predicted);

  return repo.save(m);
 }
}
