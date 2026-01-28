package org.example.web.controller;

import jakarta.validation.Valid;
import org.example.domain.model.Game;
import org.example.domain.service.GameService;
import org.example.web.model.GameResponse;
import org.example.web.model.MakeMoveRequest;
import org.example.web.model.ErrorResponse;
import org.example.web.mapper.GameWebMapper;
import org.example.domain.exception.GameNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/game")
public class GameController {

    private final GameService gameService;
    private final GameWebMapper mapper;

    public GameController(GameService gameService, GameWebMapper mapper) {
        this.gameService = gameService;
        this.mapper = mapper;
    }

    // GET метод для браузера
    @GetMapping("/new")
    public ResponseEntity<GameResponse> createNewGameGet() {
        Game game = gameService.createNewGame();
        return ResponseEntity.ok(mapper.toResponse(game));
    }

    @PostMapping("/new")
    public ResponseEntity<GameResponse> createNewGame() {
        Game game = gameService.createNewGame();
        return ResponseEntity.ok(mapper.toResponse(game));
    }

    @PostMapping("/{gameId}")
    public ResponseEntity<?> makeMove(
            @PathVariable UUID gameId,
            @RequestBody MakeMoveRequest request) {

        try {
            // Валидация хода
            if (!gameService.validateBoard(gameId, request.getBoard())) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Invalid move", "BOARD_VALIDATION_FAILED"));
            }

            // Проверка окончания игры
            if (gameService.isGameFinished(gameId)) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Game is finished", "GAME_FINISHED"));
            }

            // Сохраняем ход игрока и делаем ход компьютера НА ОСНОВЕ хода игрока
            Game gameAfterComputerMove = gameService.makeComputerMove(gameId, request.getBoard());

            return ResponseEntity.ok(mapper.toResponse(gameAfterComputerMove));

        } catch (GameNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{gameId}")
    public ResponseEntity<GameResponse> getGame(@PathVariable UUID gameId) {
        try {
            Game game = gameService.getGame(gameId);
            return ResponseEntity.ok(mapper.toResponse(game));
        } catch (GameNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @ExceptionHandler(GameNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleGameNotFound(GameNotFoundException ex) {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        return ResponseEntity.internalServerError()
                .body(new ErrorResponse("Internal server error", "INTERNAL_ERROR"));
    }
}