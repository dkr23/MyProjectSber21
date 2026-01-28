package domain.entity;

public class Item {
    public enum ItemType {
        WEAPON, FOOD, SCROLL, ELIXIR, TREASURE
    }

    public enum ItemSubtype {
        // оружие
        SWORD, DAGGER, BOW,
        // еда
        BREAD, MEAT,
        // свитки
        HEALTH_SCROLL, STRENGTH_SCROLL, AGILITY_SCROLL,
        // эликсир
        HEALING_ELIXIR, STRENGTH_ELIXIR, AGILITY_ELIXIR,
        // сокровища
        GOLD, GEM
    }

    private ItemType type;
    private ItemSubtype subtype;
    private int healthEffect;
    private int maxHealthEffect;
    private int agilityEffect;
    private int strengthEffect;
    private int value;
    private boolean isConsumable;
    private int x; // Координата X на карте
    private int y; // Координата Y на карте

    public Item(ItemType type, ItemSubtype subtype) {
        this.type = type;
        this.subtype = subtype;
        this.isConsumable = isConsumableType(type);
        this.x = -1; // -1 означает, что предмет не размещен на карте
        this.y = -1;
        initializeEffects();
    }

    public String getName() {
        switch (subtype) {
            case SWORD: return "Меч";
            case DAGGER: return "Кинжал";
            case BOW: return "Лук";
            case BREAD: return "Хлеб";
            case MEAT: return "Мясо";
            case HEALTH_SCROLL: return "Свиток здоровья";
            case STRENGTH_SCROLL: return "Свиток силы";
            case AGILITY_SCROLL: return "Свиток ловкости";
            case HEALING_ELIXIR: return "Эликсир исцеления";
            case STRENGTH_ELIXIR: return "Эликсир силы";
            case AGILITY_ELIXIR: return "Эликсир ловкости";
            case GOLD: return "Золото";
            case GEM: return "Драгоценный камень";
            default: return "Неизвестный предмет";
        }
    }

    private boolean isConsumableType(ItemType type) {
        return type == ItemType.FOOD || type == ItemType.SCROLL || type == ItemType.ELIXIR;
    }

    private void initializeEffects() {
        switch (subtype) {
            case SWORD:
                strengthEffect = 4;
                break;
            case DAGGER:
                strengthEffect = 2;
                break;
            case BOW:
                strengthEffect = 6;
                break;
            case BREAD:
                healthEffect = 8;
                break;
            case MEAT:
                healthEffect = 15;
                break;
            case HEALTH_SCROLL:
                maxHealthEffect = 3;
                break;
            case STRENGTH_SCROLL:
                strengthEffect = 2;
                break;
            case AGILITY_SCROLL:
                agilityEffect = 2;
                break;
            case HEALING_ELIXIR:
                healthEffect = 12;
                maxHealthEffect = 5;
                break;
            case STRENGTH_ELIXIR:
                strengthEffect = 3;
                break;
            case AGILITY_ELIXIR:
                agilityEffect = 3;
                break;
            case GOLD:
                value = 5;
                break;
            case GEM:
                value = 15;
                break;
        }
    }

    // Геттеры и сеттеры
    public ItemType getType() { return type; }
    public ItemSubtype getSubtype() { return subtype; }
    public int getHealthEffect() { return healthEffect; }
    public int getMaxHealthEffect() { return maxHealthEffect; }
    public int getAgilityEffect() { return agilityEffect; }
    public int getStrengthEffect() { return strengthEffect; }
    public int getValue() { return value; }
    public boolean isConsumable() { return isConsumable; }
    public int getX() { return x; }
    public int getY() { return y; }

    public void setHealthEffect(int healthEffect) {
        this.healthEffect = healthEffect;
    }
    public void setMaxHealthEffect(int maxHealthEffect) {
        this.maxHealthEffect = maxHealthEffect;
    }
    public void setAgilityEffect(int agilityEffect) {
        this.agilityEffect = agilityEffect;
    }
    public void setStrengthEffect(int strengthEffect) {
        this.strengthEffect = strengthEffect;
    }
    public void setValue(int value) {
        this.value = value;
    }
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Дополнительные методы
    public boolean isOnMap() {
        return x >= 0 && y >= 0;
    }

    public void removeFromMap() {
        this.x = -1;
        this.y = -1;
    }
}