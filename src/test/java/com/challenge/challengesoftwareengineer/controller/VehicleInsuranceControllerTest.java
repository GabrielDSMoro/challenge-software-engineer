package com.challenge.challengesoftwareengineer.controller;

import com.challenge.challengesoftwareengineer.model.request.VehicleInsuranceRequest;
import com.challenge.challengesoftwareengineer.model.response.VehicleInsuranceResponse;
import com.challenge.challengesoftwareengineer.service.VehicleInsuranceService;
import com.challenge.challengesoftwareengineer.utils.CPFUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.InputMismatchException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("VehicleInsuranceController - Testes unitarios")
public class VehicleInsuranceControllerTest {
    @Mock
    VehicleInsuranceService vehicleInsuranceService;

    @Mock
    CPFUtils cpfUtils;

    @InjectMocks
    VehicleInsuranceController vehicleInsuranceController;

    private static final String AUTHORIZATION = "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";

    @Test
    @DisplayName("Deve calcular valor de seguro com CPF valido")
    void deveCalcularValorDeSeguroComCPFValido() {
        doNothing().when(cpfUtils).validateCPF(getVehicleInsuranceRequest().customer().document());
        when(vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequest()))
                .thenReturn(getVehicleInsuranceResponse());

        ResponseEntity<?> received = vehicleInsuranceController.calculateVehicleInsuranceValue(AUTHORIZATION,getVehicleInsuranceRequest());

        assertNotNull(received);
        assertInstanceOf(VehicleInsuranceResponse.class, received.getBody());
        assertEquals(HttpStatus.OK, received.getStatusCode());
        verify(vehicleInsuranceService, times(1)).calculateVehicleInsurance(getVehicleInsuranceRequest());
    }

    @Test
    @DisplayName("Nao deve calcular valor de seguro com CPF invalido")
    void naoDeveCalcularValorDeSeguroComCPFInvalido() {
        doThrow(ResponseStatusException.class).when(cpfUtils).validateCPF(getVehicleInsuranceRequest().customer().document());

        ResponseEntity<?> received = vehicleInsuranceController.calculateVehicleInsuranceValue(AUTHORIZATION,getVehicleInsuranceRequest());

        assertNotNull(received);
        assertEquals(HttpStatus.BAD_REQUEST, received.getStatusCode());
        verify(vehicleInsuranceService, times(0)).calculateVehicleInsurance(getVehicleInsuranceRequest());
    }

    @Test
    @DisplayName("Nao deve calcular valor de seguro quando excecao ocorrer no calculo")
    void naoDeveCalcularValorDeSeguroQuandoOcorrerExcecaoNoCalculo() {
        doNothing().when(cpfUtils).validateCPF(getVehicleInsuranceRequest().customer().document());
        when(vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequest())).thenThrow(NumberFormatException.class);

        ResponseEntity<?> received = vehicleInsuranceController.calculateVehicleInsuranceValue(AUTHORIZATION, getVehicleInsuranceRequest());

        assertNotNull(received);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, received.getStatusCode());
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequest() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "São Paulo",
                75000.0
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceResponse getVehicleInsuranceResponse() {
        VehicleInsuranceResponse.Customer customerResponse = new VehicleInsuranceResponse.Customer(
                "Teste 1",
                "São Paulo",
                4125.0
        );
        return new  VehicleInsuranceResponse(customerResponse);
    }
}
