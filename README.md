# Portfolio Builder

[![Live Demo](https://img.shields.io/badge/demo-online-brightgreen)](https://portfolio-builder-yva7.onrender.com/)
[![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Neon-336791?logo=postgresql&logoColor=white)](https://neon.tech/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker&logoColor=white)](https://www.docker.com/)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

Acesse a aplicação: https://portfolio-builder-yva7.onrender.com/

Este projeto foi criado para solucionar uma dor real de investidores: entender como
aportes mensais, diferentes ativos e percentuais de alocação podem impactar o crescimento
de uma carteira ao longo do tempo. A proposta é transformar esses dados em uma simulação
simples e visual, ajudando o investidor a tomar decisões com mais clareza.

Calculadora de investimentos desenvolvida com Spring Boot.

A aplicação simula carteiras com capital inicial, aportes mensais, ativos americanos,
percentuais de alocação e evolução do patrimônio ao longo do tempo.

## Versão atual: 2.2

Esta versão amplia a lista consultada pela Twelve Data para 89 tickers: 70 ações e ETFs, 8 ETFs adicionais, 10 pares de criptomoedas e o par cambial USD/BRL. Entre os novos ETFs estão GLD, IAU, SLV, SHY, IEF, TLT, BND e VNQ. O histórico é solicitado com ajustes para dividendos e desdobramentos (`adjust=all`). A aplicação também oferece períodos de simulação de 1, 2, 3, 5, 7 e 10 anos, além de "Máximo disponível", e o ativo de renda fixa `Fixed-Rate`.

Na versão 2.2, a simulação passa a comparar a carteira com benchmarks selecionáveis no front-end. Os resultados incluem a evolução da carteira e do índice de referência no mesmo período, além de testes JUnit para os cálculos de aportes mensais e benchmark.

## Funcionalidades

- Simulação de carteiras com períodos de 1, 2, 3, 5, 7, 10 anos ou máximo disponível;
- Seleção de ativos por ticker e definição de percentuais de alocação;
- Catálogo com 89 tickers consultados: 70 ações e ETFs, 8 ETFs adicionais, 10 pares de criptomoedas e USD/BRL;
- Suporte a ações americanas, pares de criptomoedas e renda fixa personalizada;
- Seletor de benchmark no front-end: SPY (S&P 500), QQQ (Nasdaq-100), DIA (Dow Jones), IWM (Russell 2000) e VTI (mercado total dos EUA);
- Validação da alocação total da carteira, que deve somar 100%;
- Cálculo de juros compostos, aportes mensais e retorno ponderado;
- Exibição de total investido, patrimônio projetado e evolução mensal;
- Gráfico interativo com Chart.js, escala logarítmica e valores em reais;
- Atualização automática dos históricos de mercado por meio da Twelve Data, com ajustes para dividendos e desdobramentos;
- Persistência de ativos e variações em PostgreSQL/Neon.

## Tecnologias

- Java 17;
- Spring Boot 3.2.5;
- Spring Web e Spring Data JPA;
- Maven;
- PostgreSQL/Neon;
- Twelve Data;
- HTML, CSS, JavaScript e Chart.js.



## Estrutura principal

```text
Portfolio-Builder/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── Dockerfile
├── README.md
├── LICENSE
├── .env
└── src/
    ├── main/
    │   ├── java/com/example/demo/
    │   │   ├── Main.java
    │   │   ├── Clients/ApiRequest.java
    │   │   ├── Controllers/Controller.java
    │   │   ├── Databases/
    │   │   │   ├── Ativo.java
    │   │   │   └── AtivoRepository.java
    │   │   ├── dto/
    │   │   │   ├── DatasRequest.java
    │   │   │   ├── ResultadoBenchmark.java
    │   │   │   └── ResultadoInvestimento.java
    │   │   ├── Scheduled/UpScheduled.java
    │   │   └── Services/
    │   │       ├── MainService.java
    │   │       ├── AtivoService.java
    │   │       ├── PeriodoService.java
    │   │       ├── VariacaoService.java
    │   │       ├── SimulacaoService.java
    │   │       └── SalvarDados.java
    │   └── resources/
    │       ├── application.properties
    │       └── static/
    │           ├── index.html
    │           ├── style.css
    │           ├── Assets/
    │           │   ├── bull-img.png
    │           │   ├── bull-logo.png
    │           │   └── PixVerse_V6_Image_Text_540P_faça_a_segunda_fot.mp4
    │           └── Javascript/
    │               ├── UI.js
    │               ├── script.js
    │               ├── MainChart.js
    │               └── InfoRsults.js
    └── test/
        └── java/com/example/demo/Services/
            ├── MainServiceTest.java
            └── SimulacaoServiceTest.java
```

## Licença

Este projeto está disponível sob a [Licença MIT](LICENSE).
