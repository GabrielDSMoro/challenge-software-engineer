package com.challenge.challengesoftwareengineer.controller;

import com.challenge.challengesoftwareengineer.model.request.VehicleInsuranceRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@Tag(name = "VehicleInsuranceController")
public interface VehicleInsuranceSwaggerAPI {

    @Operation(
            summary = "Calcula o valor de seguro de um veículo",
            description = "Endpoint responsável por calcular o valor de seguro de um veículo pela localização")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "400", description = "Parâmetros de requisição inválidos",
            content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor",
                    content = @Content),
            @ApiResponse(responseCode = "200", description = "Valor de seguro calculado com sucesso",
                    content = @Content)
    })
    ResponseEntity<?> calculateVehicleInsuranceValue(@RequestHeader(name = "Authorization", required = true) String authorization,
                                                     @RequestBody VehicleInsuranceRequest vehicleInsuranceRequest);
}
