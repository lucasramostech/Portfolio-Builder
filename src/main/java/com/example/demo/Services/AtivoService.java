package com.example.demo.Services;

import com.example.demo.Databases.Ativo;
import com.example.demo.Databases.AtivoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Busca no banco os ativos comuns selecionados pelo usuário.
@Service
public class AtivoService {

    private final AtivoRepository ativoRepository;

    public AtivoService(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }


    // Ignora renda fixa e devolve os ativos encontrados no banco.
    public List<Ativo> buscarAtivos(List<Map<String, Object>> ativosSolicitados) {
        List<Ativo> ativosBanco = ativoRepository.findAll();
        List<Ativo> ativosCalculados = new ArrayList<>();

        for (Map<String, Object> ativoRequest : ativosSolicitados) {
            String ticker = String.valueOf(ativoRequest.get("ticker"));

            if ("Fixed-Rate".equalsIgnoreCase(ticker)) {
                continue;
            }

            Ativo ativo = ativosBanco.stream()
                .filter(ativoBanco -> ticker.equals(ativoBanco.getTicker()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                    "Ativo não encontrado: " + ticker));

            ativosCalculados.add(ativo);
        }

        return ativosCalculados;
    }

    public Ativo buscarPorTicker(String ticker) {
        return ativoRepository.findByTicker(ticker)
            .orElseThrow(() -> new IllegalArgumentException(
                "Ativo não encontrado: " + ticker));
    }
}
