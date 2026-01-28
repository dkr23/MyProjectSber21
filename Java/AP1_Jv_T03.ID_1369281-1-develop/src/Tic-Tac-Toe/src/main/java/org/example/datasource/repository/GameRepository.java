package org.example.datasource.repository;

import org.example.datasource.model.GameEntity;
import java.util.Optional;
import java.util.UUID;

public interface GameRepository {
    GameEntity save(GameEntity game);
    Optional<GameEntity> findById(UUID id);
    void delete(UUID id);
}
