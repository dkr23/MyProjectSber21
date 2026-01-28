package org.example.domain.service;

import org.example.domain.model.Game;
import org.example.domain.model.GameStatus;
import org.example.datasource.mapper.GameMapper;
import org.example.datasource.repository.GameRepository;
import org.example.domain.exception.GameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository repository;
    private final GameMapper mapper;

    public GameServiceImpl(GameRepository repository, GameMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Game makeComputerMove(UUID gameId, int[][] playerBoard) {
        // Сохраняем ход игрока
        Game playerGame = new Game(gameId, playerBoard, checkGameStatus(playerBoard));
        repository.save(mapper.toEntity(playerGame));

        // Теперь компьютер делает ход на ОСНОВЕ хода игрока
        int[][] computerBoard = minimaxAlgorithm(playerBoard);
        Game computerGame = new Game(gameId, computerBoard, checkGameStatus(computerBoard));
        repository.save(mapper.toEntity(computerGame));

        return computerGame;
    }


    @Override
    public boolean validateBoard(UUID gameId, int[][] newBoard) {
        Game currentGame = getGame(gameId);
        int[][] currentBoard = currentGame.getBoard();

        // Проверяем, что изменены только пустые клетки и только один ход
        int changes = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (currentBoard[i][j] != newBoard[i][j]) {
                    if (currentBoard[i][j] != 0) {
                        return false; // Изменен непустой элемент
                    }
                    if (newBoard[i][j] != 1) {
                        return false; // Можно ставить только 1 (игрок)
                    }
                    changes++;
                }
            }
        }
        return changes == 1; // Должен быть ровно один ход игрока
    }

    @Override
    public boolean isGameFinished(UUID gameId) {
        Game game = getGame(gameId);
        return game.getStatus() != GameStatus.IN_PROGRESS;
    }

    @Override
    public Game createNewGame() {
        int[][] initialBoard = new int[3][3]; // 0 - пусто, 1 - игрок, 2 - компьютер
        Game game = new Game(UUID.randomUUID(), initialBoard, GameStatus.IN_PROGRESS);
        repository.save(mapper.toEntity(game));
        return game;
    }

    @Override
    public Game getGame(UUID gameId) {
        return repository.findById(gameId)
                .map(mapper::toDomain)
                .orElseThrow(() -> new GameNotFoundException("Game not found: " + gameId));
    }

    private int[][] minimaxAlgorithm(int[][] board) {
        int[][] newBoard = copyBoard(board);
        int bestScore = Integer.MIN_VALUE;
        int bestRow = -1;
        int bestCol = -1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (newBoard[i][j] == 0) {
                    newBoard[i][j] = 2; // Ход компьютера
                    int score = minimax(newBoard, 0, false);
                    newBoard[i][j] = 0; // Отмена хода

                    if (score > bestScore) {
                        bestScore = score;
                        bestRow = i;
                        bestCol = j;
                    }
                }
            }
        }

        if (bestRow != -1 && bestCol != -1) {
            newBoard[bestRow][bestCol] = 2;
        }
        return newBoard;
    }

    private int minimax(int[][] board, int depth, boolean isMaximizing) {
        GameStatus status = checkGameStatus(board);

        if (status == GameStatus.COMPUTER_WON) return 10 - depth;
        if (status == GameStatus.PLAYER_WON) return depth - 10;
        if (status == GameStatus.DRAW) return 0;

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 0) {
                        board[i][j] = 2;
                        int score = minimax(board, depth + 1, false);
                        board[i][j] = 0;
                        bestScore = Math.max(score, bestScore);
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 0) {
                        board[i][j] = 1;
                        int score = minimax(board, depth + 1, true);
                        board[i][j] = 0;
                        bestScore = Math.min(score, bestScore);
                    }
                }
            }
            return bestScore;
        }
    }

    private GameStatus checkGameStatus(int[][] board) {
        // Проверка выигрышных комбинаций для компьютера
        for (int i = 0; i < 3; i++) {
            // Проверка строк
            if (board[i][0] == 2 && board[i][1] == 2 && board[i][2] == 2) {
                return GameStatus.COMPUTER_WON;
            }
            // Проверка столбцов
            if (board[0][i] == 2 && board[1][i] == 2 && board[2][i] == 2) {
                return GameStatus.COMPUTER_WON;
            }
        }
        // Проверка диагоналей
        if (board[0][0] == 2 && board[1][1] == 2 && board[2][2] == 2) {
            return GameStatus.COMPUTER_WON;
        }
        if (board[0][2] == 2 && board[1][1] == 2 && board[2][0] == 2) {
            return GameStatus.COMPUTER_WON;
        }

        // Проверка выигрышных комбинаций для игрока (1)
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == 1 && board[i][1] == 1 && board[i][2] == 1) {
                return GameStatus.PLAYER_WON;
            }
            if (board[0][i] == 1 && board[1][i] == 1 && board[2][i] == 1) {
                return GameStatus.PLAYER_WON;
            }
        }
        if (board[0][0] == 1 && board[1][1] == 1 && board[2][2] == 1) {
            return GameStatus.PLAYER_WON;
        }
        if (board[0][2] == 1 && board[1][1] == 1 && board[2][0] == 1) {
            return GameStatus.PLAYER_WON;
        }

        boolean isBoardFull = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 0) {
                    isBoardFull = false;
                    break;
                }
            }
        }
        if (isBoardFull) {
            return GameStatus.DRAW;
        }

        return GameStatus.IN_PROGRESS;
    }

    private int[][] copyBoard(int[][] original) {
        int[][] copy = new int[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }
}