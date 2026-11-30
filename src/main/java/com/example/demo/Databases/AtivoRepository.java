package com.example.demo.Databases;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repositório da table de cotações dos ativos
@Repository
public interface AtivoRepository extends JpaRepository<Ativo, Long> {
	java.util.Optional<Ativo> findByTicker(String ticker);

}