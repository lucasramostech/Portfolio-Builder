package com.example.demo.Services;

import com.example.demo.dto.ResultadoInvestimento;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Executa a simulação mensal e calcula o resultado da carteira.
@Service
public class SimulacaoService {

    // Calcula patrimônio, evolução mensal, total investido e multiplicador.
    public ResultadoInvestimento calcular(
        double capitalTotal,
        double aporteMensal,
        int menorPeriodo,
        List<Map<String, Object>> ativos,
        List<List<Double>> variacoesRecentes
    ) {
        double capitalInicial = capitalTotal;
        List<Double> feedbackList = new ArrayList<>();
        double[] saldoAtivos = new double[ativos.size()];

        // Distribui o capital inicial 
        for (int acao = 0; acao < ativos.size(); acao++) {
            double ponderacao = Double.parseDouble(
                String.valueOf(ativos.get(acao).get("percentual"))) / 100.0;

            saldoAtivos[acao] = capitalTotal * ponderacao;
        }

        for (int mes = 0; mes < menorPeriodo; mes++) {
            double novoCapitalTotal = 0.0;

            for (int acao = 0; acao < ativos.size(); acao++) {
                double ponderacao = Double.parseDouble(
                    String.valueOf(ativos.get(acao).get("percentual"))) / 100.0;
                double variacao =
                    variacoesRecentes.get(acao).get(mes) / 100.0;

                // Aplica o rendimento mensal e depois adiciona o aporte proporcional ;>
                saldoAtivos[acao] *= (1 + variacao);
                saldoAtivos[acao] += aporteMensal * ponderacao;
                novoCapitalTotal += saldoAtivos[acao];
            }


            capitalTotal = novoCapitalTotal;
            feedbackList.add(capitalTotal);
        }

        // Compara o dinheiro investido com o patrimônio final.
        double totalInvestido =
            capitalInicial + (aporteMensal * menorPeriodo);
        double multiplicadorCapital =
            totalInvestido == 0 ? 0 : capitalTotal / totalInvestido;

        return new ResultadoInvestimento(
            capitalTotal,
            totalInvestido,
            multiplicadorCapital,
            feedbackList
        );
    }

    // Função para calcular o resultado do benchmark escolhido
    public ResultadoInvestimento calcularBenchmark(
        double capitalInicial,
        double aporteMensal,
        int menorPeriodo,
        List<Double> variacoesBenchmark
    ) {
        List<Map<String, Object>> ativoBenchmark = List.of(
            Map.<String, Object>of("percentual", 100.0)
        );

        return calcular(
            capitalInicial,
            aporteMensal,
            menorPeriodo,
            ativoBenchmark,
            List.of(variacoesBenchmark)
        );
    }
}
