package com.novalabs.travelservice.domain.model.strategy;

public class ElectricVehicleStrategy implements CarbonStrategy {
    @Override
    public double calculate(double distanceKm) {
        return distanceKm * 0.05;
    }
}
