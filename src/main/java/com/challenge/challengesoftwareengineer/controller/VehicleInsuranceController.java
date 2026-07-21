package com.challenge.challengesoftwareengineer.controller;

import com.challenge.challengesoftwareengineer.model.request.VehicleInsuranceRequest;
import com.challenge.challengesoftwareengineer.model.response.VehicleInsuranceResponse;
import com.challenge.challengesoftwareengineer.service.VehicleInsuranceService;
import com.challenge.challengesoftwareengineer.utils.CPFUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.InputMismatchException;

@RestController
@Slf4j
@RequestMapping("/v1/challenge")
public class VehicleInsuranceController implements VehicleInsuranceSwaggerAPI {

    private final VehicleInsuranceService vehicleInsuranceService;
    private final CPFUtils cpfUtils;

    public VehicleInsuranceController(VehicleInsuranceService vehicleInsuranceService, CPFUtils cpfUtils) {
        this.vehicleInsuranceService = vehicleInsuranceService;
        this.cpfUtils = cpfUtils;
    }

    @Override
    @PostMapping(value = "/calculateInsuranceValues")
    public ResponseEntity<?> calculateVehicleInsuranceValue(@RequestHeader("Authorization") String authorization,
                                                            @RequestBody VehicleInsuranceRequest vehicleInsuranceRequest) {
        log.info("Vehicle insurance value calculation started: {}", vehicleInsuranceRequest.customer());
        try {
            log.info("Validação de CPF iniciada: {}", vehicleInsuranceRequest.customer().document());
            cpfUtils.validateCPF(vehicleInsuranceRequest.customer().document());
            log.info("Cálculo de valores de seguro iniciado: {}", vehicleInsuranceRequest);
            VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(vehicleInsuranceRequest);
            return ResponseEntity.ok(response);
        } catch (ResponseStatusException exception) {
            return new ResponseEntity<>(exception.getReason(), HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            return new ResponseEntity<>("Erro inesperado!",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}