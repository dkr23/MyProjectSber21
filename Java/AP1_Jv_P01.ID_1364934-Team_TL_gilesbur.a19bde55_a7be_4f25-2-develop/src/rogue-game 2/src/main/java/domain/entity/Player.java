package domain.entity;

import java.util.List;

public final class Player extends Character {
    private Backpack backpack;
    private int x, y;
    private Item equippedWeapon;
    private boolean isSleeping;
    private int treasuresCollected;
    private GameSession session;

    public Player(int maxHealth, int health, int agility, int strength) {
        this(maxHealth, health, agility, strength, null);
    }
    public boolean isSleeping() { return isSleeping; }

    public void setSleeping(boolean sleeping) {
        this.isSleeping = sleeping;
    }
    public Player(int maxHealth, int health, int agility, int strength, GameSession session) {
        super(maxHealth, health, agility, strength);
        this.backpack = new Backpack();
        this.x = 0;
        this.y = 0;
        this.equippedWeapon = null;
        this.isSleeping = false;
        this.treasuresCollected = 0;
        this.session = session;
    }

    @Override
    public boolean attack(Character target) {
        if (!(target instanceof Enemy enemy)) {
            return false;
        }

        if (isSleeping) {
            isSleeping = false;
            return false;
        }

        if (attemptAttack(enemy)) {
            int damage = calculateAttackDamage();
            enemy.takeDamage(damage);

            if (!enemy.isAlive()) {
                treasuresCollected += enemy.calculateTreasureDrop();
            }

            return true;
        }
        return false;
    }

    public void useItem(Item item) {
        if (item == null || !backpack.getItemsByType(item.getType()).contains(item)) {
            return;
        }

        switch (item.getType()) {
            case FOOD:
                heal(item.getHealthEffect());
                backpack.removeItem(item);
                break;
            case ELIXIR:
                applyTemporaryEffect(
                        item.getStrengthEffect(),
                        item.getAgilityEffect(),
                        item.getMaxHealthEffect()
                );
                backpack.removeItem(item);
                break;
            case SCROLL:
                setStrength(getStrength() + item.getStrengthEffect());
                setAgility(getAgility() + item.getAgilityEffect());
                setMaxHealth(getMaxHealth() + item.getMaxHealthEffect());
                heal(item.getMaxHealthEffect());
                backpack.removeItem(item);
                break;
            case WEAPON:
                if (equippedWeapon != null) {
                    dropWeapon();
                }
                equipWeapon(item);
                break;
            case TREASURE:
                break;
        }
    }

    public void dropWeapon() {
        Room currentRoom = session.getCurrentLevel().getRooms().stream()
                .filter(r -> r.isPositionValid(x, y))
                .findFirst()
                .orElse(null);

        if (currentRoom != null) {
            int[][] offsets = {{0,1}, {1,0}, {0,-1}, {-1,0}};
            boolean placed = false;

            for (int[] offset : offsets) {
                int dropX = x + offset[0];
                int dropY = y + offset[1];

                if (currentRoom.isPositionValid(dropX, dropY) &&
                        currentRoom.getEnemyAt(dropX, dropY) == null) {
                    equippedWeapon.setPosition(dropX, dropY);
                    currentRoom.addItem(equippedWeapon);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                equippedWeapon.setPosition(x, y);
                currentRoom.addItem(equippedWeapon);
            }
        }
        equippedWeapon = null;
    }

    public boolean pickUpItem(Item item) {
        if (item == null) return false;

        if (backpack.addItem(item)) {
            if (item.getType() == Item.ItemType.TREASURE) {
                treasuresCollected += item.getValue();
            }
            return true;
        }
        return false;
    }

    public void endTurn() {
        if (temporaryStrength == 0 && temporaryAgility == 0 && temporaryMaxHealth == 0) {
            clearTemporaryEffects();
        }

        if (isSleeping) {
            isSleeping = false;
        }
    }

    public void reset() {
        setHealth(getMaxHealth());
        clearTemporaryEffects();
        backpack = new Backpack();
        equippedWeapon = null;
        isSleeping = false;
        treasuresCollected = 0;
    }

    public void addItemToRoom(Item item, Room room) {
        if (item != null && room != null) {
            room.getItems().add(item);
        }
    }

    @Override
    public int calculateAttackDamage() {
        int baseDamage = super.calculateAttackDamage();
        if (equippedWeapon != null) {
            baseDamage += equippedWeapon.getStrengthEffect();
        }
        return baseDamage;
    }


    public void setEquippedWeapon(Item weapon) {
        this.equippedWeapon = weapon;
    }

    private void equipWeapon(Item weapon) {
        equippedWeapon = weapon;
    }

    // Геттеры и сеттеры
    public Backpack getBackpack() { return backpack; }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public Item getEquippedWeapon() { return equippedWeapon; }
    public int getTreasuresCollected() { return treasuresCollected + backpack.getTreasureValue(); }
    public void setSession(GameSession session) { this.session = session; }
    public void setTreasuresCollected(int treasuresCollected) {
        this.treasuresCollected = treasuresCollected;
    }
    public void setBackpack(Backpack backpack) {
        this.backpack = backpack;
    }
}