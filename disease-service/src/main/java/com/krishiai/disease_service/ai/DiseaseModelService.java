package com.krishiai.disease_service.ai;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class DiseaseModelService {

    private double w1;
    private double w2;
    private double w3;
    private double bias;

    @PostConstruct
    public void trainModel() {

        // Simulated trained weights (from offline training)
        w1 = 0.08;   // spot weight
        w2 = 2.5;    // color weight
        w3 = 1.8;    // moisture weight
        bias = -3.5;
    }

    public String predict(double spot,double color,double moisture){

        double score =
                (spot * w1) +
                (color * w2) +
                (moisture * w3) +
                bias;

        if(score < 0)
            return "Healthy";
        else if(score < 2)
            return "Rust";
        else
            return "Blight";
    }
}