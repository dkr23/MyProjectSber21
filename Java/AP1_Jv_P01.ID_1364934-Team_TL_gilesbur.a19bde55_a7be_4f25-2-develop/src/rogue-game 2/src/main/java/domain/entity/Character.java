package domain.entity;

public abstract sealed class Character permits Player, Enemy {
    protected int maxHealth;
    protected int health;
    protected int agility;
    protected int strength;
    protected int temporaryStrength;
    protected int temporaryAgility;
    protected int temporaryMaxHealth;

    public Character(int maxHealth, int health, int agility, int strength) {
        this.maxHealth = maxHealth;
        this.health = Math.min(health, maxHealth);
        this.agility = agility;
        this.strength = strength;
        this.temporaryStrength = 0;
        this.temporaryAgility = 0;
        this.temporaryMaxHealth = 0;
    }

    public int getMaxHealth() {
        return maxHealth + temporaryMaxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
        this.health = Math.min(health, getMaxHealth());
    }

    public int getHealth() { return health; }

    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(health, getMaxHealth()));
    }

    public int getAgility() { return agility; }
    public void setAgility(int agility) { this.agility = agility; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public int getEffectiveStrength() {
        return strength + temporaryStrength;
    }

    public int getEffectiveAgility() {
        return agility + temporaryAgility;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }

    public int calculateAttackDamage() {
        return Math.max(1, getEffectiveStrength());
    }

    public abstract boolean attack(Character target);

    public boolean attemptAttack(Character target) {
        int attackerAgility = this.getEffectiveAgility();
        int defenderAgility = target.getEffectiveAgility();

        double hitChance = 0.7 + (attackerAgility - defenderAgility) * 0.01;
        hitChance = Math.max(0.2, Math.min(0.95, hitChance));

        return Math.random() < hitChance;
    }

    public void applyTemporaryEffect(int strengthBonus, int agilityBonus, int maxHealthBonus) {
        this.temporaryStrength += strengthBonus;
        this.temporaryAgility += agilityBonus;
        this.temporaryMaxHealth += maxHealthBonus;
        this.health = Math.min(health + maxHealthBonus, getMaxHealth());
    }

    public void clearTemporaryEffects() {
        this.temporaryStrength = 0;
        this.temporaryAgility = 0;

        if (this.health > this.maxHealth) {
            this.health = this.maxHealth;
        }
        this.temporaryMaxHealth = 0;
    }

    public void setTemporaryStrength(int temporaryStrength) {
        this.temporaryStrength = temporaryStrength;
    }

    public void setTemporaryAgility(int temporaryAgility) {
        this.temporaryAgility = temporaryAgility;
    }

    public void setTemporaryMaxHealth(int temporaryMaxHealth) {
        this.temporaryMaxHealth = temporaryMaxHealth;
    }
    public void heal(int amount) {
        setHealth(getHealth() + amount);
    }
    public int getTemporaryStrength() { return temporaryStrength; }
    public int getTemporaryAgility() { return temporaryAgility; }
    public int getTemporaryMaxHealth() { return temporaryMaxHealth; }
}