package org.example.datasource.mapper;

import org.example.domain.model.Game;
import org.example.domain.model.GameStatus;
import org.example.datasource.model.GameEntity;
import org.springframework.stereotype.Component;

@Component
public class GameMapper {

    public GameEntity toEntity(Game domainGame) {
        return new GameEntity(
                domainGame.getId(),
                copyBoard(domainGame.getBoard()),
                domainGame.getStatus()
        );
    }

    public Game toDomain(GameEntity entity) {
        return new Game(
                entity.getId(),
                copyBoard(entity.getBoard()),
                entity.getStatus()
        );
    }

    private int[][] copyBoard(int[][] original) {
        int[][] copy = new int[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }
}