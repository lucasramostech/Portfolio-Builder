package com.example.demo.Services;

// Imports 
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

// Import para o test unitário
import org.junit.jupiter.api.Test;


class SimulacaoServiceTest {

    // Testa se a função de calcular com juros funciona
    @Test
    void calcularBenchmarkAppliesFullAllocationAndMonthlyContribution() {
        var resultado = new SimulacaoService().calcularBenchmark(
            100.0,
            10.0,
            1,
            List.of(10.0)
        );


        // Injeção das respostas e comparação
        assertEquals(120.0, resultado.getCapitalTotal(), 0.0001);
        assertEquals(110.0, resultado.getTotalInvestido(), 0.0001);
        assertEquals(
            120.0,
            resultado.getEvolucaoFeedBack().get(0),
            0.0001
        );

        
    }
}
