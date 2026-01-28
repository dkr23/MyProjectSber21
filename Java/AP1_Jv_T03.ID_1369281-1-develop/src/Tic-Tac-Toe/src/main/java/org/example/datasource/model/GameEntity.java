package org.example.datasource.model;

import org.example.domain.model.GameStatus;

import java.util.UUID;

public class GameEntity {
    private final UUID id;
    private final int[][] board;
    private final GameStatus status;

    public GameEntity(UUID id,int[][] board, GameStatus status){
        this.id = id;
        this.board = board;
        this.status = status;
    }

    public UUID getId(){ return id;}
    public int[][] getBoard(){ return board;}
    public GameStatus getStatus(){ return status;}
}
