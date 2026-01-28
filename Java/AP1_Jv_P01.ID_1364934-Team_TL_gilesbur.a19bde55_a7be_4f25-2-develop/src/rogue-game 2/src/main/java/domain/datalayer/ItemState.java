package domain.datalayer;

import domain.entity.Item;

public class ItemState {
    private String type;
    private String subtype;
    private int healthEffect;
    private int maxHealthEffect;
    private int agilityEffect;
    private int strengthEffect;
    private int value;
    private int x;
    private int y;

    public ItemState() {}

    public ItemState(String type, String subtype, int healthEffect, int maxHealthEffect,
                     int agilityEffect, int strengthEffect, int value, int x, int y) {
        this.type = type;
        this.subtype = subtype;
        this.healthEffect = healthEffect;
        this.maxHealthEffect = maxHealthEffect;
        this.agilityEffect = agilityEffect;
        this.strengthEffect = strengthEffect;
        this.value = value;
        this.x = x;
        this.y = y;
    }

    // Геттеры и сеттеры
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getSubtype() { return subtype; }
    public void setSubtype(String subtype) { this.subtype = subtype; }

    public int getHealthEffect() { return healthEffect; }
    public void setHealthEffect(int healthEffect) { this.healthEffect = healthEffect; }

    public int getMaxHealthEffect() { return maxHealthEffect; }
    public void setMaxHealthEffect(int maxHealthEffect) { this.maxHealthEffect = maxHealthEffect; }

    public int getAgilityEffect() { return agilityEffect; }
    public void setAgilityEffect(int agilityEffect) { this.agilityEffect = agilityEffect; }

    public int getStrengthEffect() { return strengthEffect; }
    public void setStrengthEffect(int strengthEffect) { this.strengthEffect = strengthEffect; }

    public int getValue() { return value; }
    public void setValue(int value) { this.value = value; }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
}