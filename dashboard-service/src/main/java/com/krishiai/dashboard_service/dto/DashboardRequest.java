package com.krishiai.dashboard_service.dto;

import lombok.Data;

@Data
public class DashboardRequest {

 private SatelliteRequest satellite;
 private DiseaseRequest disease;
 private MarketRequest market;
}