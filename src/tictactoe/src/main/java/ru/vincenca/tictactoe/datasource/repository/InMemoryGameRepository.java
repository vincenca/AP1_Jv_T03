package ru.vincenca.tictactoe.datasource.repository;

import ru.vincenca.tictactoe.datasource.mapper.GameDataMapper;
import ru.vincenca.tictactoe.datasource.storage.GameStorage;
import ru.vincenca.tictactoe.domain.model.Game;

import java.util.Optional;
import java.util.UUID;

/*
 Реализация репозитория.
*/

public class InMemoryGameRepository implements GameRepository {

    private final GameStorage storage;
    private final GameDataMapper mapper;

    public InMemoryGameRepository(GameStorage storage, GameDataMapper mapper) {
        this.storage = storage;
        this.mapper = mapper;
    }

    @Override
    public void save(Game game) {
        storage.save(mapper.toData(game));
    }

    @Override
    public Optional<Game> find(UUID id) {
        return storage.find(id).map(mapper::toDomain);
    }
}
