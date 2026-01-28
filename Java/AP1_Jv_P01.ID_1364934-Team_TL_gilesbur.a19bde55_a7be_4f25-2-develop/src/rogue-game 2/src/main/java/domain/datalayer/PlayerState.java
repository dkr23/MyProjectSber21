package domain.datalayer;

import domain.entity.Item;
import domain.entity.Backpack;
import java.util.List;
import java.util.ArrayList;

public class PlayerState {
    private int maxHealth;
    private int health;
    private int agility;
    private int strength;
    private int temporaryStrength;
    private int temporaryAgility;
    private int temporaryMaxHealth;
    private int x;
    private int y;
    private int treasuresCollected;
    private ItemState equippedWeapon;
    private BackpackState backpack;
    private boolean isSleeping;

    public PlayerState() {}

    public PlayerState(int maxHealth, int health, int agility, int strength,
                       int temporaryStrength, int temporaryAgility, int temporaryMaxHealth,
                       int x, int y, int treasuresCollected, ItemState equippedWeapon,
                       BackpackState backpack, boolean isSleeping) {
        this.maxHealth = maxHealth;
        this.health = health;
        this.agility = agility;
        this.strength = strength;
        this.temporaryStrength = temporaryStrength;
        this.temporaryAgility = temporaryAgility;
        this.temporaryMaxHealth = temporaryMaxHealth;
        this.x = x;
        this.y = y;
        this.treasuresCollected = treasuresCollected;
        this.equippedWeapon = equippedWeapon;
        this.backpack = backpack;
        this.isSleeping = isSleeping;
    }

    // Геттеры и сеттеры
    public int getMaxHealth() { return maxHealth; }
    public void setMaxHealth(int maxHealth) { this.maxHealth = maxHealth; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getAgility() { return agility; }
    public void setAgility(int agility) { this.agility = agility; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public int getTemporaryStrength() { return temporaryStrength; }
    public void setTemporaryStrength(int temporaryStrength) { this.temporaryStrength = temporaryStrength; }

    public int getTemporaryAgility() { return temporaryAgility; }
    public void setTemporaryAgility(int temporaryAgility) { this.temporaryAgility = temporaryAgility; }

    public int getTemporaryMaxHealth() { return temporaryMaxHealth; }
    public void setTemporaryMaxHealth(int temporaryMaxHealth) { this.temporaryMaxHealth = temporaryMaxHealth; }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public int getTreasuresCollected() { return treasuresCollected; }
    public void setTreasuresCollected(int treasuresCollected) { this.treasuresCollected = treasuresCollected; }

    public ItemState getEquippedWeapon() { return equippedWeapon; }
    public void setEquippedWeapon(ItemState equippedWeapon) { this.equippedWeapon = equippedWeapon; }

    public BackpackState getBackpack() { return backpack; }
    public void setBackpack(BackpackState backpack) { this.backpack = backpack; }

    public boolean isSleeping() { return isSleeping; }
    public void setSleeping(boolean sleeping) { isSleeping = sleeping; }
}