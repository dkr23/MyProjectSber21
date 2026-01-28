package domain.entity;

import java.util.Random;

public final class Enemy extends Character {
    public enum EnemyType {
        ZOMBIE, VAMPIRE, GHOST, OGRE, SNAKE_MAGE
    }

    public enum Hostility {
        PASSIVE(2), NEUTRAL(4), AGGRESSIVE(6);

        private final int detectionRange;
        Hostility(int range) { this.detectionRange = range; }
        public int getDetectionRange() { return detectionRange; }
    }

    private EnemyType type;
    private Hostility hostility;
    private int x, y;
    private boolean isResting;
    private boolean isInvisible;
    private boolean firstStrike;
    private boolean inCombat;

    public Enemy(EnemyType type, int difficultyLevel) {
        super(0, 0, 0, 0);
        this.type = type;
        initializeEnemyStats(difficultyLevel);
        this.x = 0;
        this.y = 0;
        this.isResting = false;
        this.isInvisible = false;
        this.firstStrike = true;
        this.inCombat = false;
    }

    private void initializeEnemyStats(int difficultyLevel) {
        int baseHealth = 10 + difficultyLevel * 2;
        int baseAgility = 5 + difficultyLevel;
        int baseStrength = 5 + difficultyLevel;

        switch (type) {
            case ZOMBIE:
                this.maxHealth = (int)(baseHealth * 1.5);
                this.health = this.maxHealth;
                this.agility = (int)(baseAgility * 0.7);
                this.strength = (int)(baseStrength * 1.0);
                this.hostility = Hostility.NEUTRAL;
                break;
            case VAMPIRE:
                this.maxHealth = (int)(baseHealth * 1.2);
                this.health = this.maxHealth;
                this.agility = (int)(baseAgility * 1.3);
                this.strength = (int)(baseStrength * 0.9);
                this.hostility = Hostility.AGGRESSIVE;
                break;
            case GHOST:
                this.maxHealth = (int)(baseHealth * 0.8);
                this.health = this.maxHealth;
                this.agility = (int)(baseAgility * 1.5);
                this.strength = (int)(baseStrength * 0.7);
                this.hostility = Hostility.PASSIVE;
                this.isInvisible = true;
                break;
            case OGRE:
                this.maxHealth = (int)(baseHealth * 2.0);
                this.health = this.maxHealth;
                this.agility = (int)(baseAgility * 0.5);
                this.strength = (int)(baseStrength * 1.8);
                this.hostility = Hostility.NEUTRAL;
                break;
            case SNAKE_MAGE:
                this.maxHealth = (int)(baseHealth * 1.0);
                this.health = this.maxHealth;
                this.agility = (int)(baseAgility * 1.8);
                this.strength = (int)(baseStrength * 0.8);
                this.hostility = Hostility.AGGRESSIVE;
                break;
        }
    }

    // Агрессивное поведение - преследование игрока
    public void moveTowardsPlayer(Player player, Room room) {
        if (!isAlive() || isResting || (isInvisible && !inCombat)) {
            return;
        }

        // Призраки не преследуют игрока
        if (type == EnemyType.GHOST && !inCombat) {
            return;
        }

        int playerX = player.getX();
        int playerY = player.getY();

        // Проверяем дистанцию обнаружения в зависимости от враждебности
        int detectionRange = hostility.getDetectionRange();
        int distance = Math.abs(playerX - x) + Math.abs(playerY - y);

        if (distance <= detectionRange) {
            // Начинаем преследование
            startCombat();

            // Двигаемся к игроку
            int dx = Integer.compare(playerX, x);
            int dy = Integer.compare(playerY, y);

            // Пробуем двигаться по горизонтали или вертикали
            if (dx != 0 && tryMove(x + dx, y, room)) {
                return;
            }
            if (dy != 0 && tryMove(x, y + dy, room)) {
                return;
            }
        }
    }

    private boolean tryMove(int newX, int newY, Room room) {
        if (room.isPositionValid(newX, newY) &&
                !isWallPosition(newX, newY, room) &&
                !isPositionOccupiedByOtherEnemy(newX, newY, room)) {

            x = newX;
            y = newY;
            return true;
        }
        return false;
    }

    private boolean isPositionOccupiedByOtherEnemy(int checkX, int checkY, Room room) {
        for (Enemy otherEnemy : room.getEnemies()) {
            if (otherEnemy != this &&
                    otherEnemy.getX() == checkX &&
                    otherEnemy.getY() == checkY &&
                    otherEnemy.isAlive()) {
                return true;
            }
        }
        return false;
    }

    // Остальные методы класса Enemy остаются без изменений
    public EnemyType getType() { return type; }
    public void setType(EnemyType type) { this.type = type; }

    public Hostility getHostility() { return hostility; }
    public void setHostility(Hostility hostility) { this.hostility = hostility; }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public boolean isFirstStrike() { return firstStrike; }

    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setResting(boolean resting) {
        this.isResting = resting;
    }

    public void setInvisible(boolean invisible) {
        this.isInvisible = invisible;
    }
    public boolean isResting() { return isResting; }
    public boolean isInvisible() { return isInvisible; }
    public boolean isInCombat() { return inCombat; }
    public void setInCombat(boolean inCombat) { this.inCombat = inCombat; }

    public void performSpecialAbility(Player player) {
        switch (type) {
            case VAMPIRE:
                if (firstStrike) {
                    firstStrike = false;
                    return;
                }
                player.setMaxHealth(player.getMaxHealth() - 1);
                player.setHealth(Math.min(player.getHealth(), player.getMaxHealth()));
                break;
            case OGRE:
                isResting = true;
                break;
            case GHOST:
                if (!inCombat && Math.random() < 0.3) {
                    isInvisible = !isInvisible;
                }
                break;
            case SNAKE_MAGE:
                if (Math.random() < 0.2) {
                    player.applyTemporaryEffect(0, -player.getEffectiveAgility(), 0);
                }
                break;
        }
    }

    public void endTurn() {
        if (type == EnemyType.OGRE && isResting) {
            isResting = false;
        }

        if (type == EnemyType.GHOST && inCombat) {
            isInvisible = false;
        }
    }

    public boolean canAttack() {
        if (type == EnemyType.OGRE) {
            return !isResting;
        }
        return true;
    }
    @Override
    public boolean attack(Character target) {
        if (!canAttack() || (isInvisible && !inCombat)) {
            return false;
        }

        if (attemptAttack(target)) {
            int damage = calculateAttackDamage();
            target.takeDamage(damage);

            if (target instanceof Player) {
                performSpecialAbility((Player) target);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean attemptAttack(Character target) {
        if (!canAttack()) return false;

        if (isInvisible && !inCombat) {
            return false;
        }

        boolean attackResult = super.attemptAttack(target);

        if (attackResult && target instanceof Player) {
            performSpecialAbility((Player) target);
        }

        return attackResult;
    }

    public int calculateTreasureDrop() {
        int baseTreasure = 1 + (maxHealth / 10) + (agility / 5) + (strength / 5);
        return baseTreasure * hostility.getDetectionRange();
    }

    public void startCombat() {
        this.inCombat = true;
        this.isInvisible = false;
    }

    public String getName() {
        switch (type) {
            case ZOMBIE: return "Зомби";
            case VAMPIRE: return "Вампир";
            case GHOST: return "Призрак";
            case OGRE: return "Огр";
            case SNAKE_MAGE: return "Змей-маг";
            default: return "Неизвестный враг";
        }
    }

    public void moveRandomly(Room room) {
        if (!isAlive()) return;

        int[] dxOptions = {-1, 0, 1, 0};
        int[] dyOptions = {0, 1, 0, -1};

        // Пробуем двигаться в случайном направлении
        for (int i = 0; i < 4; i++) {
            int randomIndex = (int) (Math.random() * 4);
            int newX = x + dxOptions[randomIndex];
            int newY = y + dyOptions[randomIndex];

            if (room.isPositionValid(newX, newY) &&
                    !isWallPosition(newX, newY, room)) {
                x = newX;
                y = newY;
                break;
            }
        }
    }

    private boolean isWallPosition(int x, int y, Room room) {
        return x == room.getX() || x == room.getX() + room.getWidth() - 1 ||
                y == room.getY() || y == room.getY() + room.getHeight() - 1;
    }
}