package com.krishiai.market_service.ai;

import org.springframework.stereotype.Service;

@Service
public class PricePredictionAI {

 public double predict(double current){

  // Simulated time series trend + seasonal factor

  double trend = current * 0.07;
  double seasonal = Math.sin(current) * 5;

  return current + trend + seasonal;
 }
}