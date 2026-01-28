package domain.entity;

import domain.FogOfWarManager;
import domain.datalayer.GameDataManager;
import domain.datalayer.GameSessionState;

public class GameSession {
    private Player player;
    private Level currentLevel;
    private int currentLevelIndex;
    private FogOfWarManager fogOfWarManager;
    private GameSessionState sessionState; // Добавляем поле для статистики

    public GameSession(Player player, int levelNumber, Level level) {
        this.player = player;
        this.currentLevelIndex = levelNumber;
        this.fogOfWarManager = new FogOfWarManager();
        this.currentLevel = level;
        // Инициализируем sessionState
        this.sessionState = new GameSessionState(levelNumber, "Player",
                System.currentTimeMillis(), 0);

        int px = player.getX();
        int py = player.getY();

        boolean placed = false;
        for (Room room : level.getRooms()) {
            if (room.contains(px, py)) {
                placed = true;
                break;
            }
        }

        if (!placed) {
            Room startRoom = null;
            for (Room r : level.getRooms()) {
                if (r.isStartingRoom()) {
                    startRoom = r;
                    break;
                }
            }

            if (startRoom == null && !level.getRooms().isEmpty()) {
                startRoom = level.getRooms().get(0);
            }

            if (startRoom != null) {
                player.setX(startRoom.getCenterX());
                player.setY(startRoom.getCenterY());
            }
        }
    }

    public GameSession(Player player) {
        this.player = player;
        this.currentLevelIndex = 1;
        this.fogOfWarManager = new FogOfWarManager();
        // Инициализируем sessionState
        this.sessionState = new GameSessionState(1, "Player",
                System.currentTimeMillis(), 0);
        initializeLevel();
    }

    public GameSession(Player player, int levelNumber) {
        this.player = player;
        this.currentLevelIndex = levelNumber;
        this.fogOfWarManager = new FogOfWarManager();
        // Инициализируем sessionState
        this.sessionState = new GameSessionState(levelNumber, "Player",
                System.currentTimeMillis(), 0);
        initializeLevel();
    }

    private void initializeLevel() {
        this.currentLevel = new Level(currentLevelIndex);
        placePlayerInStartingRoom();
    }

    private void placePlayerInStartingRoom() {
        Room startingRoom = currentLevel.getRooms().get(4);

        int centerX = startingRoom.getX() + startingRoom.getWidth() / 2;
        int centerY = startingRoom.getY() + startingRoom.getHeight() / 2;

        centerX = Math.max(startingRoom.getX() + 1, Math.min(startingRoom.getX() + startingRoom.getWidth() - 2, centerX));
        centerY = Math.max(startingRoom.getY() + 1, Math.min(startingRoom.getY() + startingRoom.getHeight() - 2, centerY));

        player.setX(centerX);
        player.setY(centerY);
    }

    public void moveToNextLevel() {
        if (currentLevelIndex >= 21) {
            gameWon();
            return;
        }
        currentLevelIndex++;
        // Обновляем уровень в статистике
        sessionState.setCurrentLevelIndex(currentLevelIndex);
        initializeLevel();

        GameDataManager dataManager = new GameDataManager();
        dataManager.saveGame(this, "Player");
        System.out.println("Автосохранение выполнено. Уровень: " + currentLevelIndex);
    }

    private void gameWon() {
        System.out.println("Поздравляем! Вы прошли все 21 уровень!");
    }

    public GameSessionState getSessionState() {
        return sessionState;
    }

    public void setSessionState(GameSessionState sessionState) {
        this.sessionState = sessionState;
    }

    public Player getPlayer() {
        return player;
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }

    public int getCurrentLevelIndex() {
        return currentLevelIndex;
    }

    public FogOfWarManager getFogOfWarManager() {
        return fogOfWarManager;
    }
}