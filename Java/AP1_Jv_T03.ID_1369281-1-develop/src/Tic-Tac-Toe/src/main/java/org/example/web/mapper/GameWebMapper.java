package org.example.web.mapper;

import org.example.domain.model.Game;
import org.example.web.model.GameResponse;
import org.springframework.stereotype.Component;

@Component
public class GameWebMapper {

    public GameResponse toResponse(Game domainGame) {
        return new GameResponse(
                domainGame.getId(),
                domainGame.getBoard(),
                domainGame.getStatus().name()
        );
    }
}