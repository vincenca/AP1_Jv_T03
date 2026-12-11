package ru.vincenca.tictactoe.domain.model;

/*
 Состояние игры
 IN_PROGRESS — есть пустые клетки и ни одна из сторон ещё не победила
 X_WON       — победа X
 O_WON       — победа O
 DRAW        — ничья (поле заполнено, победителя нет)
*/

public enum GameStatus {
    IN_PROGRESS,
    X_WON,
    O_WON,
    DRAW
}
