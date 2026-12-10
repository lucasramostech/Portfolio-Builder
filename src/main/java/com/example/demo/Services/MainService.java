package com.example.demo.Services;

import org.springframework.stereotype.Service;

import com.example.demo.Databases.Ativo;
import com.example.demo.dto.ResultadoBenchmark;
import com.example.demo.dto.ResultadoInvestimento;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Orquestra os services responsáveis pela simulação da carteira.
@Service
public class MainService {

    private final AtivoService ativoService;
    private final PeriodoService periodoService;
    private final VariacaoService variacaoService;
    private final SimulacaoService simulacaoService;


    public MainService(
        AtivoService ativoService,
        PeriodoService periodoService,
        VariacaoService variacaoService,
        SimulacaoService simulacaoService
    ) {
        this.ativoService = ativoService;
        this.periodoService = periodoService;
        this.variacaoService = variacaoService;
        this.simulacaoService = simulacaoService;
    }

    // Recebe os dados da carteira e coordena o fluxo completo da simulação.
    public ResultadoInvestimento calcularTudo(
        double capitalTotal,
        double aporteMensal,
        String tempoEscala,
        List<Map<String, Object>> ativos,
        String benchmarkTicker
    ) {
        
        // Consulta no banco os ativos comuns selecionados pelo usuário.
        List<Ativo> ativosCalculados =
            ativoService.buscarAtivos(ativos);

        String tickerBenchmark = benchmarkTicker == null
            ? ""
            : benchmarkTicker.trim();
        Ativo ativoBenchmark = tickerBenchmark.isEmpty()
            ? null
            : ativoService.buscarPorTicker(tickerBenchmark);

        List<Ativo> ativosParaPeriodo = new ArrayList<>(ativosCalculados);
        if (ativoBenchmark != null) {
            ativosParaPeriodo.add(ativoBenchmark);
        }

        // Define quantos meses serão simulados.
        int menorPeriodo =
            periodoService.determinarPeriodo(tempoEscala, ativosParaPeriodo);

        // Prepara uma sequência mensal de variações para cada ativo.
        List<List<Double>> variacoesRecentes =
            variacaoService.prepararVariacoes(
                ativos,
                ativosCalculados,
                menorPeriodo);

        // Executa o cálculo mensal da carteira.
        ResultadoInvestimento resultado = simulacaoService.calcular(
            capitalTotal,
            aporteMensal,
            menorPeriodo,
            ativos,
            variacoesRecentes 
        );

        if (ativoBenchmark == null) {
            return resultado;
        }

        List<Map<String, Object>> ativosBenchmark = List.of(
            Map.<String, Object>of(
                "ticker", tickerBenchmark,
                "percentual", 100.0
            )
        );
        List<List<Double>> variacoesBenchmark =
            variacaoService.prepararVariacoes(
                ativosBenchmark,
                List.of(ativoBenchmark),
                menorPeriodo
            );
        ResultadoInvestimento resultadoBenchmark =
            simulacaoService.calcularBenchmark(
                capitalTotal,
                aporteMensal,
                menorPeriodo,
                variacoesBenchmark.get(0)
            );

        resultado.setBenchmark(
            new ResultadoBenchmark(tickerBenchmark, resultadoBenchmark)
        );
        return resultado;
    }
    
}
