package org.example.domain.service;

import org.example.domain.model.Game;
import java.util.UUID;

public interface GameService {
    Game makeComputerMove(UUID gameId, int[][] playerBoard);
    boolean validateBoard(UUID gameId, int[][] board);
    boolean isGameFinished(UUID gameId);
    Game createNewGame();
    Game getGame(UUID gameId);
}