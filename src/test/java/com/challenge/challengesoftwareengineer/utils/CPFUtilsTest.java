package com.challenge.challengesoftwareengineer.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CPFUtils - Testes Unitarios")
public class CPFUtilsTest {

    @InjectMocks
    private CPFUtils cpfUtils;

    @Test
    @DisplayName("Deve validar um CPF valido com sucesso")
    void deveValidarCPFValidoComSucesso() {
        assertDoesNotThrow(() -> {
            cpfUtils.validateCPF("476.275.828-06");
        });
    }

    @Test
    @DisplayName("Deve lancar excecao ao validar CPF com menos de 11 digitos")
    void deveLancarExcecaoAoValidarCPFMenorQue11Digitos() {
       assertThrows(ResponseStatusException.class, () -> {
           cpfUtils.validateCPF("182.1.381-00");
       });
    }

    @Test
    @DisplayName("Deve validar corretamente um CPF com letras com sucesso")
    void deveValidarCPFComLetrasENumerosComSucesso() {
        assertDoesNotThrow(() -> {
            cpfUtils.validateCPF("47we6.a2g75c.l82sa8-06");
        });
    }

    @Test
    @DisplayName("Deve lancar excecao ao validar um CPF invalido")
    void deveLancarExcecaoAoValidarCPFInvalido() {
        assertThrows(ResponseStatusException.class, () -> {
            cpfUtils.validateCPF("476.275.828-78");
        });
    }

    @Test
    @DisplayName("Deve validar CPF sem mascara corretamente")
    void deveValidarCPFSemMascaraCorretamente() {
        assertDoesNotThrow(() -> {
            cpfUtils.validateCPF("47627582806");
        });
    }

    @Test
    @DisplayName("Deve validar CPF com espacos corretamente")
    void deveValidarCPFComEspacosCorretamente() {
        assertDoesNotThrow(() -> {
            cpfUtils.validateCPF("  47 62758 28 06  ");
        });
    }
}
