package com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.infra.config;

import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.application.servico.GestaoLivroService;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.entrada.GestaoLivroUseCase;
import com.ocoelhogabriel.springlab.biblioteca.s05_hexagonal_architecture.domain.porta.saida.LivroRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LivroConfig {

    @Bean
    public GestaoLivroUseCase gestaoLivroUseCase(LivroRepositoryPort livroRepositoryPort) {
        // Ensinando o Spring a instanciar o serviço puro de aplicação usando a porta do
        // adapter
        return new GestaoLivroService(livroRepositoryPort);
    }
}
