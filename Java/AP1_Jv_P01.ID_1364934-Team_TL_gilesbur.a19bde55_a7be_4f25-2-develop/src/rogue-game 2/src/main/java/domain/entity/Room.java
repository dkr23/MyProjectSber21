package domain.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Room {
    private final int width;
    private final int height;
    private int x, y;
    private List<Item> items;
    private List<Enemy> enemies;
    private boolean hasExit;
    private boolean isStartingRoom;
    private Position exitPosition;
    private Level level;

    public Room(Level level, int difficultyLevel, boolean isStartingRoom, int width, int height) {
        this.level = level;
        this.width = Math.max(5, Math.min(width, 12));
        this.height = Math.max(5, Math.min(height, 12));
        this.items = new ArrayList<>();
        this.enemies = new ArrayList<>();
        this.hasExit = false;
        this.isStartingRoom = isStartingRoom;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Enemy getEnemyAt(int x, int y) {
        for (Enemy enemy : enemies) {
            if (enemy.getX() == x && enemy.getY() == y) {
                return enemy;
            }
        }
        return null;
    }

    public Position getCenter() {
        return new Position(x + width / 2, y + height / 2);
    }

    public Position getRandomEdgePosition() {
        Random rand = new Random();
        int edge = rand.nextInt(4);
        switch (edge) {
            case 0: return new Position(x + 1 + rand.nextInt(width - 2), y); // top
            case 1: return new Position(x + 1 + rand.nextInt(width - 2), y + height - 1); // bottom
            case 2: return new Position(x, y + 1 + rand.nextInt(height - 2)); // left
            case 3: return new Position(x + width - 1, y + 1 + rand.nextInt(height - 2)); // right
            default: return getCenter();
        }
    }

    public void setExitPosition(int x, int y) {
        this.exitPosition = new Position(x, y);
        this.hasExit = true;
    }

    public boolean isPositionValid(int x, int y) {
        return x >= this.x && x < this.x + width &&
                y >= this.y && y < this.y + height;
    }

    public double distanceTo(Room other) {
        int dx = (this.x + this.width/2) - (other.x + other.width/2);
        int dy = (this.y + this.height/2) - (other.y + other.height/2);
        return Math.sqrt(dx*dx + dy*dy);
    }

    public void addItem(Item item) { if (item != null) items.add(item); }
    public void addEnemy(Enemy enemy) { if (enemy != null) enemies.add(enemy); }
    public void removeItem(Item item) { items.remove(item); }
    public void removeEnemy(Enemy enemy) { enemies.remove(enemy); }

    public Level getLevel() { return level; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public List<Item> getItems() { return items; }
    public List<Enemy> getEnemies() { return enemies; }
    public boolean hasExit() { return hasExit; }
    public Position getExitPosition() { return exitPosition; }
    public boolean isStartingRoom() { return isStartingRoom; }
    public void setHasExit(boolean hasExit) { this.hasExit = hasExit; }

    // Добавленные методы
    public boolean contains(int checkX, int checkY) {
        return checkX >= x && checkX < x + width &&
                checkY >= y && checkY < y + height;
    }

    public int getCenterX() {
        return x + width / 2;
    }

    public int getCenterY() {
        return y + height / 2;
    }
}