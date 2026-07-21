package com.challenge.challengesoftwareengineer.model.response;

public record VehicleInsuranceResponse(
        Customer customer
) {
    public record Customer(
            String name,
            String location,
            Double value
    ) {}
}