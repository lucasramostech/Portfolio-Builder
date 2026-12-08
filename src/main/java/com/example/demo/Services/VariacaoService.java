package com.example.demo.Services;

import com.example.demo.Databases.Ativo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

// Prepara as variações mensais de todos os ativos da carteira.
@Service
public class VariacaoService {

    public List<List<Double>> prepararVariacoes(
        List<Map<String, Object>> ativos,
        List<Ativo> ativosCalculados,
        int menorPeriodo
    ) {
        List<List<Double>> variacoesRecentes = new ArrayList<>();
        int indiceAtivo = 0;

        // Mantém uma variação na mesma posição de cada ativo solicitado.
        for (Map<String, Object> ativoRequest : ativos) {
            String ticker = String.valueOf(ativoRequest.get("ticker"));
            List<Double> ultimasVariacoes;

            if ("Fixed-Rate".equalsIgnoreCase(ticker)) {
                // Converte a taxa anual da renda fixa em taxa mensal composta.
                double taxaAnual = Double.parseDouble(
                    String.valueOf(ativoRequest.get("taxaAnual")));
                double taxaMensal =
                    Math.pow(1 + taxaAnual / 100.0, 1.0 / 12.0) - 1.0;

                ultimasVariacoes = Collections.nCopies(
                    menorPeriodo,
                    taxaMensal * 100.0);
            } else {
                // Usa o histórico mais recente do ativo no banco.
                Ativo ativo = ativosCalculados.get(indiceAtivo);
                indiceAtivo++;

                List<Double> variacoes = ativo.getVariacoes();
                int inicio = variacoes.size() - menorPeriodo;

                ultimasVariacoes = new ArrayList<>(
                    variacoes.subList(inicio, variacoes.size()));
            }

            variacoesRecentes.add(ultimasVariacoes);
        }

        return variacoesRecentes;
    }
}
