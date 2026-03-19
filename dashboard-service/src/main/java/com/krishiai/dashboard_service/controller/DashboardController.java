package com.krishiai.dashboard_service.controller;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.krishiai.dashboard_service.service.DashboardService;
import com.krishiai.dashboard_service.dto.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

 private final DashboardService service;

 @PostMapping("/insights")
 public DashboardResponse insights(@RequestBody DashboardRequest req){
  return service.getInsights(req);
 }
}