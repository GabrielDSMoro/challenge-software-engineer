package com.challenge.challengesoftwareengineer.service;

import com.challenge.challengesoftwareengineer.model.request.VehicleInsuranceRequest;
import com.challenge.challengesoftwareengineer.model.response.VehicleInsuranceResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@Slf4j
public class VehicleInsuranceService {

    private static final BigDecimal RATE_DEFAULT = BigDecimal.valueOf(0.04);
    private static final BigDecimal RATE_SAO_PAULO = BigDecimal.valueOf(0.05);
    private static final BigDecimal RATE_MEDIUM = BigDecimal.valueOf(0.055);
    private static final BigDecimal RATE_HIGH = BigDecimal.valueOf(0.06);

    public VehicleInsuranceResponse calculateVehicleInsurance(VehicleInsuranceRequest vehicleInsuranceRequest) {

        Double vehicleValue = vehicleInsuranceRequest.customer().vehicleValue();
        String location = vehicleInsuranceRequest.customer().location();

        BigDecimal rate;
        if(vehicleValue < 0) {
            log.error("Valor de veículo inválido para cálculo: {}",  vehicleValue);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Valor de veículo inválido!");
        } else if (vehicleValue <= 70_000) {
            rate = isSaoPaulo(location)
                    ? RATE_SAO_PAULO
                    : RATE_DEFAULT;
        } else if (vehicleValue < 100_000) {
            rate = RATE_MEDIUM;
        } else {
            rate = RATE_HIGH;
        }

        BigDecimal vehicleInsuranceValue =
                BigDecimal.valueOf(vehicleValue).multiply(rate);

        log.info("Valor de seguro de veículo calculado com sucesso.");
        return composeVehicleResponse(vehicleInsuranceRequest, vehicleInsuranceValue);
    }

    private VehicleInsuranceResponse composeVehicleResponse(VehicleInsuranceRequest vehicleInsuranceRequest, BigDecimal vehicleInsuranceValue) {
        VehicleInsuranceResponse.Customer customerResponse = new VehicleInsuranceResponse.Customer(vehicleInsuranceRequest.customer().name(),
                vehicleInsuranceRequest.customer().location(), formatDecimals(vehicleInsuranceValue));

        return new VehicleInsuranceResponse(customerResponse);
    }

    private Double formatDecimals(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    private Boolean isSaoPaulo(String location) {
        if (location == null) {
            return false;
        }

        String normalized = location.replace(" ", "");

        return normalized.equalsIgnoreCase("SãoPaulo")
                || normalized.equalsIgnoreCase("SaoPaulo")
                || normalized.equalsIgnoreCase("SP");
    }
}