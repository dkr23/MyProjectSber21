package org.example.di.config;

import org.example.datasource.mapper.GameMapper;
import org.example.datasource.repository.GameRepository;
import org.example.datasource.repository.InMemoryGameRepository;
import org.example.domain.service.GameService;
import org.example.domain.service.GameServiceImpl;
import org.example.web.mapper.GameWebMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public GameMapper gameMapper() {
        return new GameMapper();
    }

    @Bean
    public GameWebMapper gameWebMapper() {
        return new GameWebMapper();
    }

    @Bean
    public GameService gameService(GameRepository repository, GameMapper mapper) {
        return new GameServiceImpl(repository, mapper);
    }
}
