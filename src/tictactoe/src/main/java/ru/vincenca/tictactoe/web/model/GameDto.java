package ru.vincenca.tictactoe.web.model;

import ru.vincenca.tictactoe.domain.model.GameStatus;

import java.util.UUID;

/*
 DTO текущей игры.
*/

public class GameDto {

    private UUID id;
    private GameBoardDto board;
    private GameStatus status;

    public GameDto() {
    }

    public GameDto(UUID id, GameBoardDto board) {
        this.id = id;
        this.board = board;
    }

    public GameDto(UUID id, GameBoardDto board, GameStatus status) {
        this.id = id;
        this.board = board;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public GameBoardDto getBoard() {
        return board;
    }

    public void setBoard(GameBoardDto board) {
        this.board = board;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }
}
