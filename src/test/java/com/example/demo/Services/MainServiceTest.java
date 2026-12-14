package com.example.demo.Services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.example.demo.Databases.Ativo;

class MainServiceTest {

    // Testes de comparação de timing
    @Test
    void calculaBenchmarkComMesmoPeriodoEApresentaResultado() {
        List<Map<String, Object>> ativos = List.of(
            Map.<String, Object>of("ticker", "AAPL", "percentual", 100.0)
        );
        Ativo carteira = new Ativo("AAPL", List.of(10.0, 20.0));
        Ativo benchmark = new Ativo("SPY", List.of(5.0));
        AtivoService ativoService = new AtivoService(null) {
            @Override
            public List<Ativo> buscarAtivos(List<Map<String, Object>> ativosSolicitados) {
                return List.of(carteira);
            }

            @Override
            public Ativo buscarPorTicker(String ticker) {
                return benchmark;
            }
        };

        MainService mainService = new MainService(
            ativoService,
            new PeriodoService(),
            new VariacaoService(),
            new SimulacaoService()
        );

        var resultado = mainService.calcularTudo(
            100.0,
            10.0,
            "MAX",
            ativos,
            "SPY"
        );


        // Injeta as respostas e compara
        assertEquals(130.0, resultado.getCapitalTotal(), 0.0001);
        assertEquals("SPY", resultado.getBenchmark().getTicker());
        assertEquals(115.0, resultado.getBenchmark().getCapitalTotal(), 0.0001);
        assertEquals(110.0, resultado.getBenchmark().getTotalInvestido(), 0.0001);
        assertEquals(
            115.0,
            resultado.getBenchmark().getEvolucaoFeedBack().get(0),
            0.0001
        );
    }
}
