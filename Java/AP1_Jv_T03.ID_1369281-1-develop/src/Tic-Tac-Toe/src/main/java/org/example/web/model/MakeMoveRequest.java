package org.example.web.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MakeMoveRequest {

    @NotNull
    @Size(min = 3, max = 3)
    private int[][] board;

    public MakeMoveRequest() {}

    public MakeMoveRequest(int[][] board) {
        this.board = board;
    }

    public int[][] getBoard() { return board; }
    public void setBoard(int[][] board) { this.board = board; }
}