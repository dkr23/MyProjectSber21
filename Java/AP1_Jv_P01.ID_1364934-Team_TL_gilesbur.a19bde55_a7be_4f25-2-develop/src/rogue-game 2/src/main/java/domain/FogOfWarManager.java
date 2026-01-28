package domain;

import domain.entity.Corridor;
import domain.entity.Level;
import domain.entity.Room;
import domain.entity.Position;
import java.util.HashSet;
import java.util.Set;

public class FogOfWarManager {
    private Set<Room> exploredRooms = new HashSet<>();
    private Set<Position> visiblePositions = new HashSet<>();
    private int visionRange = 6; // Радиус видимости 6 клеток

    public void updateVisibility(int playerX, int playerY, Level level) {
        visiblePositions.clear();

        // Добавляем текущую позицию игрока
        visiblePositions.add(new Position(playerX, playerY));

        // Обновляем исследованные комнаты и текущую видимость
        for (Room room : level.getRooms()) {
            // Если игрок в комнате - помечаем ее как исследованную
            if (room.contains(playerX, playerY)) {
                exploredRooms.add(room);
            }

            // Рассчитываем видимость в радиусе 6 клеток
            calculateVisibilityRadius(playerX, playerY, room, level);
        }

        // Обрабатываем коридоры в радиусе видимости
        for (Corridor corridor : level.getCorridors()) {
            for (Position pos : corridor.getPath()) {
                if (isInVisionRange(playerX, playerY, pos.getX(), pos.getY())) {
                    visiblePositions.add(pos);
                }
            }
        }
    }

    private void calculateVisibilityRadius(int playerX, int playerY, Room room, Level level) {
        // Проходим по всем клеткам в радиусе 6 клеток от игрока
        for (int dx = -visionRange; dx <= visionRange; dx++) {
            for (int dy = -visionRange; dy <= visionRange; dy++) {
                int checkX = playerX + dx;
                int checkY = playerY + dy;

                // Проверяем, что клетка в пределах радиуса
                if (Math.abs(dx) + Math.abs(dy) <= visionRange) {
                    // Проверяем, находится ли клетка в комнате
                    if (room.contains(checkX, checkY)) {
                        // Если есть прямая видимость - добавляем в видимые
                        if (hasLineOfSight(playerX, playerY, checkX, checkY, level)) {
                            visiblePositions.add(new Position(checkX, checkY));
                        }
                    }
                }
            }
        }
    }

    private boolean isInVisionRange(int playerX, int playerY, int targetX, int targetY) {
        int dx = Math.abs(targetX - playerX);
        int dy = Math.abs(targetY - playerY);
        return dx + dy <= visionRange; // Манхэттенское расстояние <= 6
    }

    private boolean hasLineOfSight(int x0, int y0, int x1, int y1, Level level) {
        // Алгоритм Брезенхэма для проверки прямой видимости
        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);
        int sx = (x0 < x1) ? 1 : -1;
        int sy = (y0 < y1) ? 1 : -1;
        int err = dx - dy;

        int currentX = x0;
        int currentY = y0;

        while (true) {
            // Если достигли целевой точки - видимость есть
            if (currentX == x1 && currentY == y1) {
                return true;
            }

            // Проверяем, не является ли текущая позиция стеной
            if (isWall(currentX, currentY, level)) {
                return false; // Стена блокирует обзор
            }

            // Если вышли за пределы дальности обзора - прерываем
            if (!isInVisionRange(x0, y0, currentX, currentY)) {
                return false;
            }

            int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                currentX += sx;
            }
            if (e2 < dx) {
                err += dx;
                currentY += sy;
            }
        }
    }

    private boolean isWall(int x, int y, Level level) {
        // Проверяем, является ли позиция стеной комнаты
        for (Room room : level.getRooms()) {
            if ((x == room.getX() || x == room.getX() + room.getWidth() - 1 ||
                    y == room.getY() || y == room.getY() + room.getHeight() - 1) &&
                    room.contains(x, y)) {
                return true;
            }
        }
        return false;
    }

    public boolean isPositionVisible(int x, int y) {
        return visiblePositions.contains(new Position(x, y));
    }

    public boolean isRoomExplored(Room room) {
        return exploredRooms.contains(room);
    }

    public void addExploredRoom(Room room) {
        exploredRooms.add(room);
    }

    public void clearVisiblePositions() {
        visiblePositions.clear();
    }

    public Set<Position> getVisiblePositions() {
        return new HashSet<>(visiblePositions);
    }

    // Новый метод для проверки, исследована ли комната (всегда видима)
    public boolean isRoomFullyVisible(Room room) {
        return exploredRooms.contains(room);
    }
}