package domain.datalayer;

public class GameSessionState {
    private int currentLevelIndex;
    private String playerName;
    private long sessionStartTime;
    private long sessionDuration;

    // Новая статистика
    private int treasuresCollected;
    private int enemiesDefeated;
    private int foodConsumed;
    private int elixirsConsumed;
    private int scrollsUsed;
    private int attacksMade;
    private int attacksReceived;
    private int stepsTaken;
    private int roomsExplored;

    public GameSessionState() {}

    public GameSessionState(int currentLevelIndex, String playerName,
                            long sessionStartTime, long sessionDuration) {
        this.currentLevelIndex = currentLevelIndex;
        this.playerName = playerName;
        this.sessionStartTime = sessionStartTime;
        this.sessionDuration = sessionDuration;
    }

    // Старые геттеры и сеттеры
    public int getCurrentLevelIndex() { return currentLevelIndex; }
    public void setCurrentLevelIndex(int currentLevelIndex) { this.currentLevelIndex = currentLevelIndex; }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public long getSessionStartTime() { return sessionStartTime; }
    public void setSessionStartTime(long sessionStartTime) { this.sessionStartTime = sessionStartTime; }

    public long getSessionDuration() { return sessionDuration; }
    public void setSessionDuration(long sessionDuration) { this.sessionDuration = sessionDuration; }

    // Новые геттеры и сеттеры для статистики
    public int getTreasuresCollected() { return treasuresCollected; }
    public void setTreasuresCollected(int treasuresCollected) { this.treasuresCollected = treasuresCollected; }

    public int getEnemiesDefeated() { return enemiesDefeated; }
    public void setEnemiesDefeated(int enemiesDefeated) { this.enemiesDefeated = enemiesDefeated; }

    public int getFoodConsumed() { return foodConsumed; }
    public void setFoodConsumed(int foodConsumed) { this.foodConsumed = foodConsumed; }

    public int getElixirsConsumed() { return elixirsConsumed; }
    public void setElixirsConsumed(int elixirsConsumed) { this.elixirsConsumed = elixirsConsumed; }

    public int getScrollsUsed() { return scrollsUsed; }
    public void setScrollsUsed(int scrollsUsed) { this.scrollsUsed = scrollsUsed; }

    public int getAttacksMade() { return attacksMade; }
    public void setAttacksMade(int attacksMade) { this.attacksMade = attacksMade; }

    public int getAttacksReceived() { return attacksReceived; }
    public void setAttacksReceived(int attacksReceived) { this.attacksReceived = attacksReceived; }

    public int getStepsTaken() { return stepsTaken; }
    public void setStepsTaken(int stepsTaken) { this.stepsTaken = stepsTaken; }

    public int getRoomsExplored() { return roomsExplored; }
    public void setRoomsExplored(int roomsExplored) { this.roomsExplored = roomsExplored; }


    public void incrementEnemiesDefeated() { enemiesDefeated++; }
    public void incrementFoodConsumed() { foodConsumed++; }
    public void incrementElixirsConsumed() { elixirsConsumed++; }
    public void incrementScrollsUsed() { scrollsUsed++; }
    public void incrementAttacksMade() { attacksMade++; }
    public void incrementAttacksReceived() { attacksReceived++; }
    public void incrementStepsTaken() { stepsTaken++; }
    public void incrementRoomsExplored() { roomsExplored++; }
}