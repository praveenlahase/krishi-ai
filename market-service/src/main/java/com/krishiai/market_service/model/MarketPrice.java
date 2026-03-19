package com.krishiai.market_service.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class MarketPrice {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String crop;
 private String district;

 private double currentPrice;
 private double predictedPrice;

 private LocalDateTime createdAt = LocalDateTime.now();
}
