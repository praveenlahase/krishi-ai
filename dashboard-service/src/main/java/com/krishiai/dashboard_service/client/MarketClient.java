package com.krishiai.dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.krishiai.dashboard_service.dto.MarketRequest;
import com.krishiai.dashboard_service.dto.MarketResponse;

@FeignClient(name="market", url="http://localhost:8083")
public interface MarketClient {

 @PostMapping("/market/predict")
 MarketResponse predict(@RequestBody MarketRequest req);
}