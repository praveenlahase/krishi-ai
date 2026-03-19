package com.krishiai.dashboard_service.dto;

import lombok.Data;

@Data
public class DashboardResponse {

 private double fieldHealthScore;
 private String predictedDisease;
 private String advisory;
 private double expectedPrice;
}