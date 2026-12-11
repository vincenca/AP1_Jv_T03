package ru.vincenca.tictactoe.datasource.model;

import java.util.Arrays;

/*
 Модель игрового поля для хранения
*/

public class GameBoardData {

    private final int[][] cells;

    public GameBoardData() {
        this.cells = new int[3][3];
    }

    public GameBoardData(int[][] cells) {
        if (cells == null || cells.length != 3) {
            throw new IllegalArgumentException("cells must be 3x3");
        }

        this.cells = new int[3][];

        for (int i = 0; i < 3; i++) {
            this.cells[i] = Arrays.copyOf(cells[i], 3);
        }
    }

    public int[][] getCells() {
        int[][] copy = new int[3][3];

        for (int i = 0; i < 3; i++) {
            copy[i] = Arrays.copyOf(cells[i], 3);
        }

        return copy;
    }
}
