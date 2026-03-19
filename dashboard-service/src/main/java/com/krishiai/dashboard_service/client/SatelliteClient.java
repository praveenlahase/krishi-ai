package com.krishiai.dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.krishiai.dashboard_service.dto.SatelliteRequest;
import com.krishiai.dashboard_service.dto.SatelliteResponse;

@FeignClient(name="satellite", url="http://localhost:8084")
public interface SatelliteClient {

 @PostMapping("/satellite/analyze")
 SatelliteResponse analyze(@RequestBody SatelliteRequest req);
}