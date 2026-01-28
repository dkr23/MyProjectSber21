package domain.datalayer;

import java.util.List;
import java.util.ArrayList;

public class LevelState {
    private int levelNumber;
    private List<RoomState> rooms;
    private List<CorridorState> corridors;

    public LevelState() {
        this.rooms = new ArrayList<>();
        this.corridors = new ArrayList<>();
    }

    public LevelState(int levelNumber, List<RoomState> rooms, List<CorridorState> corridors) {
        this.levelNumber = levelNumber;
        this.rooms = rooms;
        this.corridors = corridors;
    }

    // Геттеры и сеттеры
    public int getLevelNumber() { return levelNumber; }
    public void setLevelNumber(int levelNumber) { this.levelNumber = levelNumber; }

    public List<RoomState> getRooms() { return rooms; }
    public void setRooms(List<RoomState> rooms) { this.rooms = rooms; }

    public List<CorridorState> getCorridors() { return corridors; }
    public void setCorridors(List<CorridorState> corridors) { this.corridors = corridors; }
}