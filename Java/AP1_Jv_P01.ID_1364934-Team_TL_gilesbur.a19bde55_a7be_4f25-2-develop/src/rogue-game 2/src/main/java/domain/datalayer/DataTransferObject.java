package domain.datalayer;

import domain.entity.*;
import java.util.List;
import java.util.ArrayList;

public class DataTransferObject {
    private PlayerState playerState;
    private LevelState levelState;
    private List<ScoreRecord> scoreRecords;
    private GameSessionState sessionState;

    // Конструкторы
    public DataTransferObject() {
        this.scoreRecords = new ArrayList<>();
    }

    public DataTransferObject(PlayerState playerState, LevelState levelState,
                              List<ScoreRecord> scoreRecords, GameSessionState sessionState) {
        this.playerState = playerState;
        this.levelState = levelState;
        this.scoreRecords = scoreRecords;
        this.sessionState = sessionState;
    }

    // Геттеры и сеттеры
    public PlayerState getPlayerState() { return playerState; }
    public void setPlayerState(PlayerState playerState) { this.playerState = playerState; }

    public LevelState getLevelState() { return levelState; }
    public void setLevelState(LevelState levelState) { this.levelState = levelState; }

    public List<ScoreRecord> getScoreRecords() { return scoreRecords; }
    public void setScoreRecords(List<ScoreRecord> scoreRecords) { this.scoreRecords = scoreRecords; }

    public GameSessionState getSessionState() { return sessionState; }
    public void setSessionState(GameSessionState sessionState) { this.sessionState = sessionState; }
}