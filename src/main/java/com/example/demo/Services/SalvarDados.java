package com.example.demo.Services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.scheduling.annotation.Scheduled;

import com.example.demo.Databases.Ativo;
import com.example.demo.Databases.AtivoRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Classe que salva no banco de dados as novas cotações

@Service
public class SalvarDados {

    // Invocamos a var de repository 
    private final AtivoRepository ativoRepository;


    public SalvarDados(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }

    @Transactional

    public void salvarHistoricoMensal(Map<String, Object> historicoGeral) {

        // Array dos variations
        List<Ativo> entidadesParaSalvar = new ArrayList<>();

        // Loops para pegar as info necessárias 

        historicoGeral.forEach((ticker, conteudo) -> {
        Map<String, Object> ativoData = (Map<String, Object>) conteudo;
        List<Map<String, Object>> values = (List<Map<String, Object>>) ativoData.get("values");

        if (values != null && values.size() > 1) {
            List<Double> variacoes = new ArrayList<>();

            // Percorre em ordem cronológica inversa
            for (int i = values.size() - 1; i > 0; i--) {
                double precoAnterior = Double.parseDouble(values.get(i).get("close").toString());
                double precoAtual = Double.parseDouble(values.get(i - 1).get("close").toString());

                double variacaoPercentual = ((precoAtual - precoAnterior) / precoAnterior) * 100;
                variacoes.add(Math.round(variacaoPercentual * 100.0) / 100.0);
            }

                // Reutiliza o registro, -> para nao adicionar ad infinitum
                Ativo entidade = ativoRepository.findByTicker(ticker)
                    .orElseGet(() -> new Ativo(ticker, variacoes));
                entidade.setTicker(ticker);
                entidade.setVariacoes(variacoes);
            entidadesParaSalvar.add(entidade);
        }
    });

    ativoRepository.saveAll(entidadesParaSalvar);

}
}
