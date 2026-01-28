package domain.entity;

import java.util.*;

public class Backpack {
    private static final int MAX_ITEMS_PER_TYPE = 9;
    private Map<Item.ItemType, List<Item>> itemsByType;

    public Backpack() {
        this.itemsByType = new HashMap<>();
        for (Item.ItemType type : Item.ItemType.values()) {
            itemsByType.put(type, new ArrayList<>());
        }
    }

    public boolean addItem(Item item) {
        if (item == null) return false;

        List<Item> itemsOfType = itemsByType.get(item.getType());

        if (item.getType() == Item.ItemType.TREASURE && !itemsOfType.isEmpty()) {
            // Для сокровищ увеличиваем значение существующего предмета
            Item existing = itemsOfType.get(0);
            existing.setValue(existing.getValue() + item.getValue());
            return true;
        }

        if (itemsOfType.size() < MAX_ITEMS_PER_TYPE) {
            itemsOfType.add(item);
            return true;
        }
        return false;
    }

    public Item removeItem(Item.ItemType type) {
        List<Item> itemsOfType = itemsByType.get(type);
        if (!itemsOfType.isEmpty()) {
            return itemsOfType.remove(itemsOfType.size() - 1);
        }
        return null;
    }

    public boolean removeItem(Item item) {
        if (item == null) return false;
        return itemsByType.get(item.getType()).remove(item);
    }

    public List<Item> getItemsByType(Item.ItemType type) {
        return new ArrayList<>(itemsByType.get(type));
    }

    public boolean hasSpaceForType(Item.ItemType type) {
        return type == Item.ItemType.TREASURE ||
                itemsByType.get(type).size() < MAX_ITEMS_PER_TYPE;
    }

    public int getItemCount(Item.ItemType type) {
        return itemsByType.get(type).size();
    }

    public List<Item> getAllItems() {
        List<Item> allItems = new ArrayList<>();
        for (List<Item> items : itemsByType.values()) {
            allItems.addAll(items);
        }
        return allItems;
    }

    public int getTreasureValue() {
        List<Item> treasures = itemsByType.get(Item.ItemType.TREASURE);
        if (treasures.isEmpty()) return 0;
        return treasures.get(0).getValue();
    }
}