package ru.vincenca.tictactoe.domain.service;

import ru.vincenca.tictactoe.datasource.repository.GameRepository;
import ru.vincenca.tictactoe.domain.exception.InvalidGameStateException;
import ru.vincenca.tictactoe.domain.model.Game;
import ru.vincenca.tictactoe.domain.model.GameBoard;
import ru.vincenca.tictactoe.domain.model.GameStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 Сервис игры, реализующий логику крестиков-ноликов с использованием
 алгоритма Минимакс для определения хода компьютера.
*/

public class MinimaxGameService implements GameService {

    private final GameRepository repository;

    public MinimaxGameService(GameRepository repository) {
        this.repository = repository;
    }

/*
 Возвращает игру с добавленным ходом компьютера.
 Компьютер делает ход, используя алгоритм Минимакс для выбора наилучшей
 ячейки.
*/

    @Override
    public Game getNextMove(Game game) {
        int[][] cells = copyOf(game.getBoard().getCells());
        int[] bestMove = findBestMove(cells);

        if (bestMove == null) {
            return game;
        }

        GameBoard newBoard = new GameBoard(cells);

        newBoard.setCell(bestMove[0], bestMove[1], GameBoard.O);

        return new Game(game.getId(), newBoard);
    }

/*
 Валидирует ход пользователя.
 Проверяет, является ли поставленный пользователем (X) ход допустимым,
 основываясь на предыдущем состоянии игры.
*/

    @Override
    public void validate(Game game) {
        if (game == null) {
            throw new InvalidGameStateException("Game must not be null");
        }
        Optional<Game> previousOpt = repository.find(game.getId());
        if (previousOpt.isEmpty()) {
            throw new InvalidGameStateException(
                "Game with id " + game.getId() + " not found");
        }
        Game previous = previousOpt.get();

        int[][] prev = previous.getBoard().getCells();
        int[][] curr = game.getBoard().getCells();
        int prevFilled = 0;
        int currFilled = 0;
        List<String> differences = new ArrayList<>();
        int newRow = -1;
        int newCol = -1;
        int newValue = GameBoard.EMPTY;

        for (int i = 0; i < GameBoard.SIZE; i++) {
            for (int j = 0; j < GameBoard.SIZE; j++) {
                if (prev[i][j] != GameBoard.EMPTY) {
                    prevFilled++;
                }
                if (curr[i][j] != GameBoard.EMPTY) {
                    currFilled++;
                }
                if (prev[i][j] != curr[i][j]) {
                    differences.add(String.format("[%d,%d]: %d -> %d", i, j, prev[i][j], curr[i][j]));
                    if (prev[i][j] == GameBoard.EMPTY) {
                        newRow = i;
                        newCol = j;
                        newValue = curr[i][j];
                    }
                }
            }
        }

        if (currFilled - prevFilled != 1) {
            throw new InvalidGameStateException(
                "Expected exactly one new move, but got " + (currFilled - prevFilled));
        }
        if (differences.size() != 1) {
            throw new InvalidGameStateException(
                "Previous moves were changed: " + String.join(", ", differences));
        }
        if (newValue != GameBoard.X) {
            throw new InvalidGameStateException(
                "New move must be X (user), but got " + newValue + " at [" + newRow + "," + newCol + "]");
        }

        GameStatus prevStatus = getGameStatus(previous.getBoard());
        if (prevStatus != GameStatus.IN_PROGRESS) {
            throw new InvalidGameStateException(
                "Game is already over: " + prevStatus);
        }
    }

/*
 Определяет текущий статус игры на основе состояния игрового поля.
 Проверяет наличие победителя (по строкам, столбцам, диагоналям),
 ничью или то, что игра еще продолжается.
*/

    @Override
    public GameStatus getGameStatus(GameBoard board) {
        int[][] c = board.getCells();
        // строки
        for (int i = 0; i < GameBoard.SIZE; i++) {
            if (c[i][0] != GameBoard.EMPTY
                && c[i][0] == c[i][1]
                && c[i][1] == c[i][2]) {
                return c[i][0] == GameBoard.X ? GameStatus.X_WON : GameStatus.O_WON;
            }
        }
        // столбцы
        for (int j = 0; j < GameBoard.SIZE; j++) {
            if (c[0][j] != GameBoard.EMPTY
                && c[0][j] == c[1][j]
                && c[1][j] == c[2][j]) {
                return c[0][j] == GameBoard.X ? GameStatus.X_WON : GameStatus.O_WON;
            }
        }
        // главная диагональ
        if (c[0][0] != GameBoard.EMPTY
            && c[0][0] == c[1][1]
            && c[1][1] == c[2][2]) {
            return c[0][0] == GameBoard.X ? GameStatus.X_WON : GameStatus.O_WON;
        }
        // побочная диагональ
        if (c[0][2] != GameBoard.EMPTY
            && c[0][2] == c[1][1]
            && c[1][1] == c[2][0]) {
            return c[0][2] == GameBoard.X ? GameStatus.X_WON : GameStatus.O_WON;
        }
        // ничья — поле полностью заполнено
        for (int i = 0; i < GameBoard.SIZE; i++) {
            for (int j = 0; j < GameBoard.SIZE; j++) {
                if (c[i][j] == GameBoard.EMPTY) {
                    return GameStatus.IN_PROGRESS;
                }
            }
        }
        return GameStatus.DRAW;
    }

/*
 Находит лучший ход для компьютера (O) на заданном игровом поле.
 Перебирает все пустые ячейки, симулирует ход компьютера в каждую из них
 и оценивает полученное состояние с помощью функции `minimax`.
 Возвращает координаты лучшей ячейки.
 */

    private int[] findBestMove(int[][] board) {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = null;

        for (int i = 0; i < GameBoard.SIZE; i++) {
            for (int j = 0; j < GameBoard.SIZE; j++) {
                if (board[i][j] == GameBoard.EMPTY) {
                    board[i][j] = GameBoard.O;

                    int score = minimax(board, 0, false, Integer.MIN_VALUE, Integer.MAX_VALUE);

                    board[i][j] = GameBoard.EMPTY;

                    if (score > bestScore) {
                        bestScore = score;
                        bestMove = new int[]{i, j};
                    }
                }
            }
        }

        return bestMove;
    }

    private int minimax(int[][] board, int depth, boolean isMaximizing, int alpha, int beta) {
        int score = evaluate(board);
        if (score == 10) return score - depth;
        if (score == -10) return score + depth;
        if (isFull(board)) return 0;

        if (isMaximizing) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < GameBoard.SIZE; i++) {
                for (int j = 0; j < GameBoard.SIZE; j++) {
                    if (board[i][j] == GameBoard.EMPTY) {
                        board[i][j] = GameBoard.O;
                        int value = minimax(board, depth + 1, false, alpha, beta);
                        board[i][j] = GameBoard.EMPTY;
                        best = Math.max(best, value);
                        alpha = Math.max(alpha, best);
                        if (beta <= alpha) {
                            return best;
                        }
                    }
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < GameBoard.SIZE; i++) {
                for (int j = 0; j < GameBoard.SIZE; j++) {
                    if (board[i][j] == GameBoard.EMPTY) {
                        board[i][j] = GameBoard.X;
                        int value = minimax(board, depth + 1, true, alpha, beta);
                        board[i][j] = GameBoard.EMPTY;
                        best = Math.min(best, value);
                        beta = Math.min(beta, best);
                        if (beta <= alpha) {
                            return best;
                        }
                    }
                }
            }
            return best;
        }
    }

/*
 Определяет оценку текущего состояния игрового поля.

 Возвращает:
 10, если компьютер (O) выиграл
 -10, если пользователь (X) выиграл
 0, если ничья или игра продолжается
*/

    private int evaluate(int[][] board) {
        // строки
        for (int i = 0; i < GameBoard.SIZE; i++) {
            if (board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                if (board[i][0] == GameBoard.O) return 10;
                if (board[i][0] == GameBoard.X) return -10;
            }
        }
        // столбцы
        for (int j = 0; j < GameBoard.SIZE; j++) {
            if (board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                if (board[0][j] == GameBoard.O) return 10;
                if (board[0][j] == GameBoard.X) return -10;
            }
        }
        // диагонали
        if (board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            if (board[0][0] == GameBoard.O) return 10;
            if (board[0][0] == GameBoard.X) return -10;
        }
        if (board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            if (board[0][2] == GameBoard.O) return 10;
            if (board[0][2] == GameBoard.X) return -10;
        }
        return 0;
    }

/*
 Проверяет, полностью ли заполнено игровое поле
*/

    private boolean isFull(int[][] board) {
        for (int i = 0; i < GameBoard.SIZE; i++) {
            for (int j = 0; j < GameBoard.SIZE; j++) {
                if (board[i][j] == GameBoard.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

/*
 Создает копию двумерного массива
*/

    private static int[][] copyOf(int[][] src) {
        int[][] copy = new int[src.length][];
        for (int i = 0; i < src.length; i++) {
            copy[i] = java.util.Arrays.copyOf(src[i], src[i].length);
        }
        return copy;
    }
}
