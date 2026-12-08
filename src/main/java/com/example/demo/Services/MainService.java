package com.example.demo.Services;

import org.springframework.stereotype.Service;

import com.example.demo.Databases.Ativo;
import com.example.demo.dto.ResultadoInvestimento;

import java.util.List;
import java.util.Map;

// Classe que calcula a regra do negócio (compounding)
@Service
public class MainService {

    private final AtivoService ativoService;
    private final PeriodoService periodoService;
    private final VariacaoService variacaoService;


    public MainService(
        AtivoService ativoService,
        PeriodoService periodoService,
        VariacaoService variacaoService
    ) {
        this.ativoService = ativoService;
        this.periodoService = periodoService;
        this.variacaoService = variacaoService;
    }

    // Método principal do software
        public ResultadoInvestimento calcularTudo(double capitalTotal, double aporteMensal, String tempoEscala,List<Map<String, Object>> ativos) {
        
        // Listas e variaveis 
        List<Double> feedbackList = new java.util.ArrayList<>();
        double capitalInicial = capitalTotal;
        List<Ativo> ativosCalculados =
            ativoService.buscarAtivos(ativos);

        int menorPeriodo =
            periodoService.determinarPeriodo(tempoEscala, ativosCalculados);

        List<List<Double>> variacoesRecentes =
            variacaoService.prepararVariacoes(
                ativos,
                ativosCalculados,
                menorPeriodo);


        double[] saldoAtivos = new double[ativos.size()];
        for (int acao = 0; acao < ativos.size(); acao++) {
            double ponderacao = Double.parseDouble(
                String.valueOf(ativos.get(acao).get("percentual"))) / 100.0;
            saldoAtivos[acao] = capitalTotal * ponderacao;
        }

        // Juros com rebalançeamento por padrao aqui 
        for (int mes = 0; mes < menorPeriodo; mes++) {

            double novoCapitalTotal = 0.0;

            for (int acao = 0; acao < ativos.size(); acao++) {
                double ponderacao = Double.parseDouble(String.valueOf(ativos.get(acao).get("percentual"))) / 100.0;
                double variacao = variacoesRecentes.get(acao).get(mes) / 100.0;

                saldoAtivos[acao] *= (1 + variacao);
                saldoAtivos[acao] += aporteMensal * ponderacao;
                novoCapitalTotal += saldoAtivos[acao];
            }
            capitalTotal = novoCapitalTotal;
            feedbackList.add(capitalTotal);
        }


        //Calcular total investido e multiplicador de capital
        double totalInvestido = capitalInicial + (aporteMensal * menorPeriodo);
        double multiplicadorCapital = totalInvestido == 0 ? 0 : capitalTotal / totalInvestido;

        // Return do obj para atualizações futuras ficarem mais fácei
        return new ResultadoInvestimento(
            capitalTotal,
            totalInvestido,
            multiplicadorCapital,
            feedbackList
        );
    }
    
}
