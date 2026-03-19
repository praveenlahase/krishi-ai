package com.krishiai.dashboard_service.dto;

import lombok.Data;

@Data
public class DiseaseRequest {

 private String crop;
 private double spotPercent;
 private double colorIndex;
 private double moistureLevel;
}