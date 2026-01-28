package domain.datalayer;

import java.util.List;
import java.util.ArrayList;

public class RoomState {
    private int levelNumber; // Добавлено это поле
    private int width;
    private int height;
    private int x;
    private int y;
    private boolean hasExit;
    private boolean isStartingRoom;
    private PositionState exitPosition;
    private List<ItemState> items;
    private List<EnemyState> enemies;

    public RoomState() {
        this.items = new ArrayList<>();
        this.enemies = new ArrayList<>();
    }

    public RoomState(int levelNumber, int width, int height, int x, int y, boolean hasExit,
                     boolean isStartingRoom, PositionState exitPosition,
                     List<ItemState> items, List<EnemyState> enemies) {
        this.levelNumber = levelNumber; // Инициализация нового поля
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.hasExit = hasExit;
        this.isStartingRoom = isStartingRoom;
        this.exitPosition = exitPosition;
        this.items = items;
        this.enemies = enemies;
    }

    // Добавьте геттер и сеттер для levelNumber
    public int getLevelNumber() { return levelNumber; }
    public void setLevelNumber(int levelNumber) { this.levelNumber = levelNumber; }

    // Остальные геттеры и сеттеры остаются без изменений
    public int getWidth() { return width; }
    public void setWidth(int width) { this.width = width; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public boolean isHasExit() { return hasExit; }
    public void setHasExit(boolean hasExit) { this.hasExit = hasExit; }

    public boolean isStartingRoom() { return isStartingRoom; }
    public void setStartingRoom(boolean startingRoom) { isStartingRoom = startingRoom; }

    public PositionState getExitPosition() { return exitPosition; }
    public void setExitPosition(PositionState exitPosition) { this.exitPosition = exitPosition; }

    public List<ItemState> getItems() { return items; }
    public void setItems(List<ItemState> items) { this.items = items; }

    public List<EnemyState> getEnemies() { return enemies; }
    public void setEnemies(List<EnemyState> enemies) { this.enemies = enemies; }
}