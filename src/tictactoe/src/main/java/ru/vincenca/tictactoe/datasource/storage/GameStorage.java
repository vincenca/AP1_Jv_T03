package ru.vincenca.tictactoe.datasource.storage;

import ru.vincenca.tictactoe.datasource.model.GameData;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/*
 Хранилище текущих игр.
*/

public class GameStorage {

    private final ConcurrentHashMap<UUID, GameData> games = new ConcurrentHashMap<>();

    public void save(GameData game) {
        games.put(game.getId(), game);
    }

    public Optional<GameData> find(UUID id) {
        return Optional.ofNullable(games.get(id));
    }
}
