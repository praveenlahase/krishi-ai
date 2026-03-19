package com.krishiai.satellite_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
public class SatelliteData {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String farmId;
 private double ndvi;
 private double soilMoisture;
 private double temperature;
 private double rainfallForecast;
 private double fieldHealthScore;
}
