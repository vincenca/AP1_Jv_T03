package ru.vincenca.tictactoe.datasource.mapper;

import ru.vincenca.tictactoe.datasource.model.GameData;
import ru.vincenca.tictactoe.domain.model.Game;

/*
 Маппер текущей игры между domain и datasource.
*/

public class GameDataMapper {

    private final GameBoardDataMapper boardMapper;

    public GameDataMapper(GameBoardDataMapper boardMapper) {
        this.boardMapper = boardMapper;
    }

    public GameData toData(Game game) {
        return new GameData(game.getId(), boardMapper.toData(game.getBoard()));
    }

    public Game toDomain(GameData data) {
        return new Game(data.getId(), boardMapper.toDomain(data.getBoard()));
    }
}
