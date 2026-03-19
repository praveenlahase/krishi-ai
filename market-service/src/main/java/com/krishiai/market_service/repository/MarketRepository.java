package com.krishiai.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishiai.market_service.model.MarketPrice;

public interface MarketRepository extends JpaRepository<MarketPrice,Long> {
}