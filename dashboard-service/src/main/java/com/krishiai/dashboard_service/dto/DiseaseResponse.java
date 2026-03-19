package com.krishiai.dashboard_service.dto;

import lombok.Data;

@Data
public class DiseaseResponse {

 private String predictedDisease;
 private String advisory;
}