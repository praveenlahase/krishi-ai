package com.krishiai.satellite_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krishiai.satellite_service.model.SatelliteData;

public interface SatelliteRepository extends JpaRepository<SatelliteData,Long> {
}
