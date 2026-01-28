package domain.datalayer;

public class PositionState {
    private int x;
    private int y;

    public PositionState() {}

    public PositionState(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Геттеры и сеттеры
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
}