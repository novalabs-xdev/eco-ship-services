package com.novalabs.travelservice.domain.model.strategy;

public class TrainStrategy implements CarbonStrategy {
    @Override
    public double calculate(double distanceKm) {
        return distanceKm * 0.02;
    }
}
