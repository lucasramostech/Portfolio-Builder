package com.example.demo.Services;

import com.example.demo.Databases.Ativo;
import com.example.demo.Databases.AtivoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Service para verificar a existencia do ativo
@Service
public class AtivoService {

    private final AtivoRepository ativoRepository;

    public AtivoService(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }


    // Função para buscar ativos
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
}
