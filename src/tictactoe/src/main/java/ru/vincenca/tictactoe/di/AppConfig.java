package ru.vincenca.tictactoe.di;

import ru.vincenca.tictactoe.datasource.mapper.GameBoardDataMapper;
import ru.vincenca.tictactoe.datasource.mapper.GameDataMapper;
import ru.vincenca.tictactoe.datasource.repository.GameRepository;
import ru.vincenca.tictactoe.datasource.repository.InMemoryGameRepository;
import ru.vincenca.tictactoe.datasource.storage.GameStorage;
import ru.vincenca.tictactoe.domain.service.GameService;
import ru.vincenca.tictactoe.domain.service.MinimaxGameService;
import ru.vincenca.tictactoe.web.mapper.GameBoardDtoMapper;
import ru.vincenca.tictactoe.web.mapper.GameDtoMapper;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

/*
 Spring-конфигурация графа зависимостей

 Содержит бины:
   GameStorage    — singleton-хранилище текущих игр
   GameRepository — репозиторий для работы с хранилищем
   GameService    — сервис, использующий репозиторий
   мапперы domain <-> datasource и domain <-> web
*/

@Configuration
public class AppConfig {

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public GameStorage gameStorage() {
        return new GameStorage();
    }

    @Bean
    public GameBoardDataMapper gameBoardDataMapper() {
        return new GameBoardDataMapper();
    }

    @Bean
    public GameDataMapper gameDataMapper(GameBoardDataMapper gameBoardDataMapper) {
        return new GameDataMapper(gameBoardDataMapper);
    }

    @Bean
    public GameRepository gameRepository(GameStorage gameStorage, GameDataMapper gameDataMapper) {
        return new InMemoryGameRepository(gameStorage, gameDataMapper);
    }

    @Bean
    public GameService gameService(GameRepository gameRepository) {
        return new MinimaxGameService(gameRepository);
    }

    @Bean
    public GameBoardDtoMapper gameBoardDtoMapper() {
        return new GameBoardDtoMapper();
    }

    @Bean
    public GameDtoMapper gameDtoMapper(GameBoardDtoMapper gameBoardDtoMapper) {
        return new GameDtoMapper(gameBoardDtoMapper);
    }
}
