package com.example.demo.dto;

import java.util.List;

// Response para a resposta do benchmark
public class ResultadoBenchmark {

    // Encapsulamento de geral
    private final String ticker;
    private final double capitalTotal;
    private final double totalInvestido;
    private final double multiplicadorCapital;
    private final List<Double> evolucaoFeedBack;

    public ResultadoBenchmark(String ticker, ResultadoInvestimento resultado) {
        this.ticker = ticker;
        this.capitalTotal = resultado.getCapitalTotal();
        this.totalInvestido = resultado.getTotalInvestido();
        this.multiplicadorCapital = resultado.getMultiplicadorCapital();
        this.evolucaoFeedBack = resultado.getEvolucaoFeedBack();
    }


    // Getters
    public String getTicker() {
        return ticker;
    }

    public double getCapitalTotal() {
        return capitalTotal;
    }

    public double getTotalInvestido() {
        return totalInvestido;
    }

    public double getMultiplicadorCapital() {
        return multiplicadorCapital;
    }

    public List<Double> getEvolucaoFeedBack() {
        return evolucaoFeedBack;
    }
}
