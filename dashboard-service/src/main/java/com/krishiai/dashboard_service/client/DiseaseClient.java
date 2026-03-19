package com.krishiai.dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.krishiai.dashboard_service.dto.DiseaseRequest;
import com.krishiai.dashboard_service.dto.DiseaseResponse;

@FeignClient(name="disease", url="http://localhost:8082")
public interface DiseaseClient {

 @PostMapping("/disease/predict")
 DiseaseResponse predict(@RequestBody DiseaseRequest req);
}