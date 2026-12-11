package ru.vincenca.tictactoe.domain.model;

import java.util.Objects;
import java.util.UUID;

/*
 Текущая игра: идентификатор (UUID) и игровое поле.
*/

public class Game {

    private final UUID id;
    private final GameBoard board;

    public Game(UUID id, GameBoard board) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.board = Objects.requireNonNull(board, "board must not be null");
    }

    public UUID getId() {
        return id;
    }

    public GameBoard getBoard() {
        return board;
    }
}
