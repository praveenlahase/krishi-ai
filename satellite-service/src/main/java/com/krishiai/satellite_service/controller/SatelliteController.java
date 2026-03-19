package com.krishiai.satellite_service.controller;

import org.springframework.web.bind.annotation.*;

import com.krishiai.satellite_service.dto.SatelliteRequest;
import com.krishiai.satellite_service.model.SatelliteData;
import com.krishiai.satellite_service.service.SatelliteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/satellite")
@RequiredArgsConstructor
public class SatelliteController {

 private final SatelliteService service;

 @PostMapping("/analyze")
 public SatelliteData analyze(@RequestBody SatelliteRequest req){
  return service.analyze(req);
 }
}