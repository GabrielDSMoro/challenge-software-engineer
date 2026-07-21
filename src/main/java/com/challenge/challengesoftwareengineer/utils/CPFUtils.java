package com.challenge.challengesoftwareengineer.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
@Slf4j
public class CPFUtils {

    public void validateCPF(String cpfDocument) {
        String cpfTrimmed = cpfDocument.trim().replaceAll("\\D", "").replace("-", "").replace(".","");
        if(cpfTrimmed.length() != 11 || cpfTrimmed.matches("(\\d)\\1{10}")) {
            log.error("CPF de tamanho ou números inválidos: {}", cpfTrimmed);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CPF de tamanho ou números inválidos: " +  cpfTrimmed);
        }

        try {
            int firstDigit = findFirstDigit(cpfTrimmed);
            int secondDigit = findSecondDigit(cpfTrimmed);

            if (firstDigit != (cpfTrimmed.charAt(9) - '0') && (secondDigit != (cpfTrimmed.charAt(10) - '0'))) {
                log.error("CPF informado não é válido! {}", cpfTrimmed);
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CPF informado não é válido!");
            }
        } catch (Exception e) {
            log.error("Erro inesperado ao validar CPF. {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Erro de formatação de CPF.");
        }
    }

    private int findFirstDigit(String cpfTrimmed) {
        int soma = 0;
        int peso = 10;
        for (int i = 0; i < 9; i++) {
            soma += (cpfTrimmed.charAt(i) - '0') * peso--;
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : 11 - resto;
    }

    private int findSecondDigit(String cpfTrimmed) {
        int soma = 0;
        int peso = 11;
        for (int i = 0; i < 10; i++) {
            soma += (cpfTrimmed.charAt(i) - '0') * peso--;
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : 11 - resto;
    }
}
