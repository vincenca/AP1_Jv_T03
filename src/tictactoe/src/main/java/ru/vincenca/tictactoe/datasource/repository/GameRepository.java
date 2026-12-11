package ru.vincenca.tictactoe.datasource.repository;

import ru.vincenca.tictactoe.domain.model.Game;

import java.util.Optional;
import java.util.UUID;

/*
 Репозиторий для работы с хранилищем текущих игр.
*/

public interface GameRepository {

    /* Сохраняет (перезаписывает) состояние текущей игры. */
    void save(Game game);

    /* Возвращает текущую игру по идентификатору, если она существует. */
    Optional<Game> find(UUID id);
}
