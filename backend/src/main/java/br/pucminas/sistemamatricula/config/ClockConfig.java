package br.pucminas.sistemamatricula.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

/**
 * Relógio usado pelos serviços para saber a data de "hoje".
 * Nos testes ele é substituído por um relógio fixo, para testar as regras do período de matrículas.
 */
@Configuration
public class ClockConfig {

    @Bean
    public Clock clock() {
        return Clock.system(ZoneId.of("America/Sao_Paulo"));
    }
}
