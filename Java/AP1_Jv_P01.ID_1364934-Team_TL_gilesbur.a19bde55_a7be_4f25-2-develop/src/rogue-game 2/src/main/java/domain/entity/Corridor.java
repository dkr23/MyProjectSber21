package domain.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Corridor {
    private List<Position> path;
    private Room fromRoom;
    private Room toRoom;
    private Random random = new Random();

    public Corridor(Room fromRoom, Room toRoom) {
        this.fromRoom = fromRoom;
        this.toRoom = toRoom;
        this.path = new ArrayList<>();
        generatePath();
    }

    private void generatePath() {
        Position start = fromRoom.getRandomEdgePosition();
        Position end = toRoom.getRandomEdgePosition();

        if (random.nextBoolean()) {
            addHorizontalPath(start, new Position(end.getX(), start.getY()));
            addVerticalPath(new Position(end.getX(), start.getY()), end);
        } else {
            addVerticalPath(start, new Position(start.getX(), end.getY()));
            addHorizontalPath(new Position(start.getX(), end.getY()), end);
        }
    }

    private void addHorizontalPath(Position from, Position to) {
        int step = from.getX() < to.getX() ? 1 : -1;
        for (int x = from.getX(); x != to.getX(); x += step) {
            path.add(new Position(x, from.getY()));
        }
        path.add(to);
    }

    private void addVerticalPath(Position from, Position to) {
        int step = from.getY() < to.getY() ? 1 : -1;
        for (int y = from.getY(); y != to.getY(); y += step) {
            path.add(new Position(from.getX(), y));
        }
        path.add(to);
    }

    public List<Position> getPath() { return path; }
    public Room getFromRoom() { return fromRoom; }
    public Room getToRoom() { return toRoom; }
}
