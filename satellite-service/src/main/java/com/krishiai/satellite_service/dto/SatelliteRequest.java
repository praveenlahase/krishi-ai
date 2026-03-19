package com.krishiai.satellite_service.dto;

import lombok.Data;

@Data
public class SatelliteRequest {

 private String farmId;
 private double ndvi;
 private double soilMoisture;
 private double temperature;
 private double rainfallForecast;
}
