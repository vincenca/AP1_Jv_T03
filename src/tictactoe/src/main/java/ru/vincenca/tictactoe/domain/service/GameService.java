package ru.vincenca.tictactoe.domain.service;

import ru.vincenca.tictactoe.domain.model.Game;
import ru.vincenca.tictactoe.domain.model.GameBoard;
import ru.vincenca.tictactoe.domain.model.GameStatus;

/*
 Сервис бизнес-логики игры
*/

public interface GameService {

/*
 Возвращает игру с ходом компьютера, вычисленным алгоритмом «Минимакс».
 Исходная игра при этом не изменяется.
*/

    Game getNextMove(Game game);

/*
 Проверяет корректность поля текущей игры: предыдущие ходы не должны
 быть изменены, добавлен один новый ход пользователя (X).
*/

    void validate(Game game);

/*
 Определяет статус игры по состоянию поля:
 есть ли победитель (и кто именно), ничья или игра продолжается.
*/

    GameStatus getGameStatus(GameBoard board);
}
