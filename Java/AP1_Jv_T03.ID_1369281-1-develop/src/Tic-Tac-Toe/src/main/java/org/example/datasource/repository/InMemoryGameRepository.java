package org.example.datasource.repository;

import org.example.datasource.model.GameEntity;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryGameRepository implements GameRepository {

    private final Map<UUID, GameEntity> storage = new ConcurrentHashMap<>();

    @Override
    public GameEntity save(GameEntity game) {
        storage.put(game.getId(), game);
        return game;
    }

    @Override
    public Optional<GameEntity> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void delete(UUID id) {
        storage.remove(id);
    }
}