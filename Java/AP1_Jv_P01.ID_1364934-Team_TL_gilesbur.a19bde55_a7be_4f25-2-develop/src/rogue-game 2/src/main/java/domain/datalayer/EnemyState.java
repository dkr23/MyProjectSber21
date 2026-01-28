package domain.datalayer;

public class EnemyState {
    private String type;
    private String hostility;
    private int maxHealth;
    private int health;
    private int agility;
    private int strength;
    private int x;
    private int y;
    private boolean isResting;
    private boolean isInvisible;
    private boolean firstStrike;
    private boolean inCombat;

    public EnemyState() {}

    public EnemyState(String type, String hostility, int maxHealth, int health,
                      int agility, int strength, int x, int y, boolean isResting,
                      boolean isInvisible, boolean firstStrike, boolean inCombat) {
        this.type = type;
        this.hostility = hostility;
        this.maxHealth = maxHealth;
        this.health = health;
        this.agility = agility;
        this.strength = strength;
        this.x = x;
        this.y = y;
        this.isResting = isResting;
        this.isInvisible = isInvisible;
        this.firstStrike = firstStrike;
        this.inCombat = inCombat;
    }

    // Геттеры и сеттеры
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getHostility() { return hostility; }
    public void setHostility(String hostility) { this.hostility = hostility; }

    public int getMaxHealth() { return maxHealth; }
    public void setMaxHealth(int maxHealth) { this.maxHealth = maxHealth; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getAgility() { return agility; }
    public void setAgility(int agility) { this.agility = agility; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public boolean isResting() { return isResting; }
    public void setResting(boolean resting) { isResting = resting; }

    public boolean isInvisible() { return isInvisible; }
    public void setInvisible(boolean invisible) { isInvisible = invisible; }

    public boolean isFirstStrike() { return firstStrike; }
    public void setFirstStrike(boolean firstStrike) { this.firstStrike = firstStrike; }

    public boolean isInCombat() { return inCombat; }
    public void setInCombat(boolean inCombat) { this.inCombat = inCombat; }
}