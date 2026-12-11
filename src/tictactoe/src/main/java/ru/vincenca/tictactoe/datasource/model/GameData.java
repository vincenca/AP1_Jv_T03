package ru.vincenca.tictactoe.datasource.model;

import java.util.UUID;

/*
 Модель текущей игры для хранения
*/

public class GameData {

    private final UUID id;
    private final GameBoardData board;

    public GameData(UUID id, GameBoardData board) {
        this.id = id;
        this.board = board;
    }

    public UUID getId() {
        return id;
    }

    public GameBoardData getBoard() {
        return board;
    }
}
