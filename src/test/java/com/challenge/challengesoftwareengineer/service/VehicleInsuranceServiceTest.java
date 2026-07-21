package com.challenge.challengesoftwareengineer.service;

import com.challenge.challengesoftwareengineer.model.request.VehicleInsuranceRequest;
import com.challenge.challengesoftwareengineer.model.response.VehicleInsuranceResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("VehicleInsuranceService - Testes unitarios")
public class VehicleInsuranceServiceTest {

    @InjectMocks
    private VehicleInsuranceService vehicleInsuranceService;

    @Test
    @DisplayName("Deve calcular os valores de seguro corretamente quando valor menor que 70000")
    void deveCalcularCorretamenteParaValorMenorQue70000() {

        VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestMenorQue70000());

        assertNotNull(response);
        assertInstanceOf(VehicleInsuranceResponse.class,response);
        assertEquals(2249.28, response.customer().value());
    }

    @Test
    @DisplayName("Deve calcular os valores de seguro corretamente quando valor menor que 70000 e localizado em São Paulo")
    void deveCalcularCorretamenteParaValorMenorQue70000EmSaoPaulo() {

        VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestMenorQue70000SaoPaulo());

        assertNotNull(response);
        assertInstanceOf(VehicleInsuranceResponse.class,response);
        assertEquals("São Paulo",response.customer().location());
        assertEquals(2261.04, response.customer().value());
    }

    @Test
    @DisplayName("Deve calcular os valores de seguro corretamente quando valor menor que 70000 e localizado em São Paulo sem acento")
    void deveCalcularCorretamenteParaValorMenorQue70000EmSaoPauloSemAcento() {

        VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestSaoPauloVariacao1());

        assertNotNull(response);
        assertInstanceOf(VehicleInsuranceResponse.class,response);
        assertEquals("Saopaulo",response.customer().location());
        assertEquals(2261.04, response.customer().value());
    }

    @Test
    @DisplayName("Deve calcular os valores de seguro corretamente quando valor menor que 70000 e localizado em São Paulo abreviado")
    void deveCalcularCorretamenteParaValorMenorQue70000EmSaoPauloAbreviado() {

        VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestSaoPauloVariacao2());

        assertNotNull(response);
        assertInstanceOf(VehicleInsuranceResponse.class,response);
        assertEquals("sp",response.customer().location());
        assertEquals(2261.04, response.customer().value());
    }

    @Test
    @DisplayName("Deve calcular os valores de seguro corretamente quando valor maior que 70000 e menor que 100000")
    void deveCalcularCorretamenteParaValorMaiorQue70000EMenorQue100000() {

        VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestMaiorQue70000MenorQue100000());

        assertNotNull(response);
        assertInstanceOf(VehicleInsuranceResponse.class,response);
        assertEquals(4675.0, response.customer().value());
    }

    @Test
    @DisplayName("Deve calcular os valores de seguro corretamente quando valor maior que 100000")
    void deveCalcularCorretamenteParaValorMaiorQue100000() {

        VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestMaiorQue100000());

        assertNotNull(response);
        assertInstanceOf(VehicleInsuranceResponse.class,response);
        assertEquals(11893.89, response.customer().value());
    }

    @Test
    @DisplayName("Deve calcular os valores de seguro corretamente quando a localizacao for nula")
    void deveCalcularCorretamenteParaLocalizacaoNula() {
        VehicleInsuranceResponse response = vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestLocalizacaoNula());

        assertNotNull(response);
        assertInstanceOf(VehicleInsuranceResponse.class,response);
        assertNull(response.customer().location());
        assertEquals(400.0, response.customer().value());
    }

    @Test
    @DisplayName("Deve lançar excecao quando o valor do veiculo for negativo")
    void deveLancarExcecaoParaValorNegativo() {
        assertThrows(ResponseStatusException.class, () -> vehicleInsuranceService.calculateVehicleInsurance(getVehicleInsuranceRequestValorNegativo()));
    }


    private VehicleInsuranceRequest getVehicleInsuranceRequestMenorQue70000SaoPaulo() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "São Paulo",
                45220.87
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequestSaoPauloVariacao1() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "Saopaulo",
                45220.87
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequestSaoPauloVariacao2() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "sp",
                45220.87
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequestMenorQue70000() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "São José dos Campos",
                56231.90
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequestMaiorQue70000MenorQue100000() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "Assis",
                85000.0
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequestMaiorQue100000() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "São Caetano",
                198231.50
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequestValorNegativo() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                "São Caetano",
                -92134.00
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }

    private VehicleInsuranceRequest getVehicleInsuranceRequestLocalizacaoNula() {
        VehicleInsuranceRequest.Customer customerRequest = new VehicleInsuranceRequest.Customer(
                "Teste 1",
                "47627582806",
                LocalDate.of(2001,7,18),
                null,
                10000.0
        );

        return new  VehicleInsuranceRequest(customerRequest);
    }
}
