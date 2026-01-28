package org.example.web.model;

import java.util.UUID;

public class GameResponse {
    private final UUID id;
    private final int[][] board;
    private final String status;

    public GameResponse(UUID id, int[][] board, String status) {
        this.id = id;
        this.board = board;
        this.status = status;
    }

    public UUID getId() { return id; }
    public int[][] getBoard() { return board; }
    public String getStatus() { return status; }
}