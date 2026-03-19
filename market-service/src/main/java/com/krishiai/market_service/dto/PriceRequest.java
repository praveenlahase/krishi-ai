package com.krishiai.market_service.dto;

import lombok.Data;

@Data
public class PriceRequest {

 private String crop;
 private String district;
 private double currentPrice;
}