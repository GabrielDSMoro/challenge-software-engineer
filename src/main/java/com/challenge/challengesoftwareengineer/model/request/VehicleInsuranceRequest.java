package com.challenge.challengesoftwareengineer.model.request;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.time.LocalDate;

public record VehicleInsuranceRequest(
        Customer customer
) {
    public record Customer (
        String name,
        String document,
        LocalDate birthday,
        String location,
        @JsonAlias("vehicle_value")
        Double vehicleValue
    ) {}
}