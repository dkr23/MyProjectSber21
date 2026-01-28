package domain.datalayer;

import java.util.List;
import java.util.ArrayList;

public class CorridorState {
    private List<PositionState> path;
    private int fromRoomIndex;
    private int toRoomIndex;

    public CorridorState() {
        this.path = new ArrayList<>();
    }

    public CorridorState(List<PositionState> path, int fromRoomIndex, int toRoomIndex) {
        this.path = path;
        this.fromRoomIndex = fromRoomIndex;
        this.toRoomIndex = toRoomIndex;
    }

    // Геттеры и сеттеры
    public List<PositionState> getPath() { return path; }
    public void setPath(List<PositionState> path) { this.path = path; }

    public int getFromRoomIndex() { return fromRoomIndex; }
    public void setFromRoomIndex(int fromRoomIndex) { this.fromRoomIndex = fromRoomIndex; }

    public int getToRoomIndex() { return toRoomIndex; }
    public void setToRoomIndex(int toRoomIndex) { this.toRoomIndex = toRoomIndex; }
}