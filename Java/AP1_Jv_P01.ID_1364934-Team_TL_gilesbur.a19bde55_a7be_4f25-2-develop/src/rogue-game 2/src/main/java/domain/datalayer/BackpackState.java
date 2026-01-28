package domain.datalayer;

import java.util.List;
import java.util.ArrayList;

public class BackpackState {
    private List<ItemState> weapons;
    private List<ItemState> food;
    private List<ItemState> elixirs;
    private List<ItemState> scrolls;
    private List<ItemState> treasures;

    public BackpackState() {
        this.weapons = new ArrayList<>();
        this.food = new ArrayList<>();
        this.elixirs = new ArrayList<>();
        this.scrolls = new ArrayList<>();
        this.treasures = new ArrayList<>();
    }

    public BackpackState(List<ItemState> weapons, List<ItemState> food,
                         List<ItemState> elixirs, List<ItemState> scrolls,
                         List<ItemState> treasures) {
        this.weapons = weapons;
        this.food = food;
        this.elixirs = elixirs;
        this.scrolls = scrolls;
        this.treasures = treasures;
    }

    // Геттеры и сеттеры
    public List<ItemState> getWeapons() { return weapons; }
    public void setWeapons(List<ItemState> weapons) { this.weapons = weapons; }

    public List<ItemState> getFood() { return food; }
    public void setFood(List<ItemState> food) { this.food = food; }

    public List<ItemState> getElixirs() { return elixirs; }
    public void setElixirs(List<ItemState> elixirs) { this.elixirs = elixirs; }

    public List<ItemState> getScrolls() { return scrolls; }
    public void setScrolls(List<ItemState> scrolls) { this.scrolls = scrolls; }

    public List<ItemState> getTreasures() { return treasures; }
    public void setTreasures(List<ItemState> treasures) { this.treasures = treasures; }
}