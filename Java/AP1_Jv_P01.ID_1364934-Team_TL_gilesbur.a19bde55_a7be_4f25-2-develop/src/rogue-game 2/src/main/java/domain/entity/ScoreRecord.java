package domain.entity;

import java.io.Serializable;

public class ScoreRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String playerName;
    private final int level;
    private final int treasures;

    public ScoreRecord(String playerName, int level, int treasures) {
        this.playerName = playerName;
        this.level = level;
        this.treasures = treasures;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getLevel() {
        return level;
    }

    public int getTreasures() {
        return treasures;
    }

    @Override
    public String toString() {
        return String.format("%s - Уровень: %d, Сокровища: %d", playerName, level, treasures);
    }
}
