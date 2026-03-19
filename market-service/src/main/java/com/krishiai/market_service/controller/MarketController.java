package com.krishiai.market_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krishiai.market_service.dto.PriceRequest;
import com.krishiai.market_service.model.MarketPrice;
import com.krishiai.market_service.service.MarketService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/market")
@RequiredArgsConstructor
public class MarketController {

 private final MarketService service;

 @PostMapping("/predict")
 public MarketPrice predict(
      @RequestBody PriceRequest req){

  return service.predict(req);
 }
}
