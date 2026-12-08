package com.example.demo.Services;

import com.example.demo.Databases.Ativo;
import org.springframework.stereotype.Service;

import java.util.List;

// Determina a duração da simulação em meses.
@Service
public class PeriodoService {

    public int determinarPeriodo(String tempoEscala, List<Ativo> ativosCalculados) {
        // Usa o histórico mais curto entre os ativos comuns.
        int menorPeriodo = Integer.MAX_VALUE;

        for (Ativo ativo : ativosCalculados) {
            List<Double> variacoes = ativo.getVariacoes();

            if (variacoes.size() < menorPeriodo) {
                menorPeriodo = variacoes.size();
            }
        }

        // Converte o período escolhido pelo usuário em meses.
        int periodoEscolhido = switch (tempoEscala) {
            case "1" -> 12;
            case "2" -> 24;
            case "3" -> 36;
            case "5" -> 60;
            case "7" -> 84;
            case "10" -> 120;
            default -> Integer.MAX_VALUE;
        };

        if (menorPeriodo == Integer.MAX_VALUE) {
            return periodoEscolhido == Integer.MAX_VALUE ? 120 : periodoEscolhido;
        }

        // Não permite simular por mais meses do que o histórico disponível.
        return Math.min(menorPeriodo, periodoEscolhido);
    }
}
