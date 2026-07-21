# Challenge - Software Engineer 🚀

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.0-6DB33F?style=for-the-badge&logo=spring)
![Lombok](https://img.shields.io/badge/Lombok-FF3131?style=for-the-badge&logo=lombok)
![Swagger 3](https://img.shields.io/badge/Open_API_3-25A162?style=for-the-badge&logo=swagger)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5)
![Coverage](https://img.shields.io/badge/coverage-98%25-blue?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-3.9.9-C71A36?style=for-the-badge&logo=apache-maven)

## Conteúdos

- [Introdução](#introdução)
- [Arquitetura](#arquitetura)
- [Solução Aplicada](#solução-aplicada)
- [Docker](#docker)
- [Instalação](#instalação)
- [Uso](#uso)
- [Possíveis Erros Tratados](#possíveis-erros-tratados)
- [Decisões Técnicas](#decisões-técnicas)
- [Testes Unitários](#testes-unitários)
- [FAQ](#faq)

## Introdução

Este projeto implementa uma API REST responsável pelo cálculo do valor de seguro veicular a partir do valor do veículo
e da localização do proprietário, incluindo validação de CPF, tratamento de erros e documentação da API via OpenAPI/Swagger.


## Arquitetura

A arquitetura implementada neste projeto é a Arquitetura em Camadas. Por ter apenas um endpoint de cálculo e nenhuma
camada de persistência, optei por essa arquitetura.

```
src
├── controller
├── service
├── model
    ├── request
    ├── response
├── utils
└── config
```

1. Controller -> Contém a camada que recebe requisição HTTP de cálculo de valor de seguro.
2. Service -> Contém a lógica e o cálculo do valor do seguro.
3. Model -> Contém as classes de entrada (Request) e saída (Response) dentro das sub-pastas.
4. Utils -> Contém a classe de utilitários para validação do CPF.
5. Config -> Contém a classe de configuração do Swagger utilizado no projeto.

## Solução aplicada

Para o desafio, foi proposto calcular os valores de seguro com base no valor do veículo e na localidade do cliente:

| Valor do veículo         | Localização    | Regra |
| ------------------------ | -------------- |-------|
| ≤ R$70.000               | São Paulo      | 5%    |
| ≤ R$70.000               | Demais cidades | 4%    |
| > R$70.000 e ≤ R$100.000 | Qualquer       | 5.5%  |
| > R$100.000              | Qualquer       | 6%    |

Como solução, estão inclusos os seguintes pontos: 

- Validação de número de CPF prevendo tratamento para caracteres não-numéricos, combinações e tamanhos inválidos. 
- Cálculo de valor de seguro a ser pago dividido nos 4 tiers.

Para tal, o endpoint para calcular esses valores foi desenvolvido:

POST - /calculateInsuranceValues

Exemplo de Request:
```json
{
  "customer": {
    "name": "José da Silva",
    "document": "452.703.510-05",
    "birthday": "1997-01-20",
    "location": "Rio de Janeiro",
    "vehicleValue": 45000.0
  }
}
```

Exemplo de Response:
```json
{
  "customer": {
    "name": "José da Silva",
    "location": "Rio de Janeiro",
    "value": 1800.0
  }
}
  ```

Para acessar esse endpoint, basta iniciar a aplicação e acessar o Swagger implementado na solução via url:

`http://localhost:8080/swagger-ui/index.html`

## Docker

O projeto está disponível no Docker Hub pela seguinte url:

`https://hub.docker.com/r/gabrieldsmoro/challenge-software-engineer`

## Instalação

```bash
git clone https://github.com/GabrielDSMoro/challenge-software-engineer.git
cd challenge-software-engineer
mvn clean install
```

## Uso

```bash
mvn spring-boot:run
```

Basta rodar o projeto com o comando acima. Não é necessário nenhum parâmetro ou configuração adicional.

## Possíveis erros tratados

Neste projeto, fiz o tratamento de erros para alguns cenários. Os mesmos estão sendo considerados nos testes unitários
presentes na solução.

Alguns são:

| Status HTTP                 | Motivo                                   |
|-----------------------------|------------------------------------------|
| 400 - Bad Request           | CPF inválido                             |
| 400 - Bad Request           | CPF com total de caracteres menor que 11 |
| 400 - Bad Request           | Valor do veículo negativo                |
| 500 - Internal Server Error | Exceção não capturada                    |

## Decisões Técnicas

Durante a elaboração do projeto, alguns cenários exigiram que eu tomasse decisões técnicas. São elas:

1. Utilização do BigDecimal para evitar erros de precisão financeira no cálculo do valor do seguro;
2. Validação do CPF isolada numa classe utilitária para reutilização em novos fluxos.
3. Exceptions tratadas por meio de ResponseStatusException para padronização e melhor legibilidade.
4. Documentação da API utilizando OpenAPI 3.
5. Lombok para implementação de SLF4J para geração de logs.

## Testes Unitários

Para os testes unitários do projeto, utilizei o JUnit5 com Mockito inclusos na dependência `spring-boot-starter-webmvc-test`.

Os testes unitários cobrem os seguintes cenários:

- cálculo de seguro;
- validação de CPF;
- cenários de erro na controller, service e utils;
- tratamento de exceções.

Cobertura: 98%.

Para verificar o relatório de cobertura dos testes unitários, basta rodar o comando 

```bash
mvn clean install
```

e conferir o arquivo na pasta target -> site -> index.html.

## FAQ

#### Teve uso de IA Generativa na execução do projeto?

Sim. Consultei ferramentas de Inteligência Artificial para reescrever o método de cálculo de seguro na classe VehicleInsuranceService
de modo a deixá-lo mais legível e eficiente. Além disso, consultei a IA para validar e sugerir melhorias nesse documento de ReadMe.

#### Que ferramentas utilizou durante a execução do projeto?

- Para consulta de dependências necessárias, consultei o site `https://mvnrepository.com/`;
- Para geração de alguns CPFs, utilizei o site `https://www.4devs.com.br/gerador_de_cpf`;
- Para exemplo de token Bearer válido, utilizei o site `https://jwt.io`;

Feito por [GabrielDSMoro](https://github.com/GabrielDSMoro)