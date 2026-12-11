package ru.vincenca.tictactoe.web.mapper;

import ru.vincenca.tictactoe.domain.model.Game;
import ru.vincenca.tictactoe.web.model.GameDto;

/*
 Маппер текущей игры между domain и web.
*/

public class GameDtoMapper {

    private final GameBoardDtoMapper boardMapper;

    public GameDtoMapper(GameBoardDtoMapper boardMapper) {
        this.boardMapper = boardMapper;
    }

    public GameDto toDto(Game game) {
        return new GameDto(game.getId(), boardMapper.toDto(game.getBoard()));
    }

    public Game toDomain(GameDto dto) {
        return new Game(dto.getId(), boardMapper.toDomain(dto.getBoard()));
    }
}
