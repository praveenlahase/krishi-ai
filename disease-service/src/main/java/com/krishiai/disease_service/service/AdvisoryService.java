package com.krishiai.disease_service.service;

import org.springframework.stereotype.Service;

@Service
public class AdvisoryService {

 public String getAdvice(String disease){

  return switch (disease){

   case "Blight" ->
    "Use copper fungicide and reduce irrigation.";

   case "Rust" ->
    "Apply sulfur spray and improve ventilation.";

   default ->
    "Crop healthy. Maintain soil moisture.";
  };
 }
}
