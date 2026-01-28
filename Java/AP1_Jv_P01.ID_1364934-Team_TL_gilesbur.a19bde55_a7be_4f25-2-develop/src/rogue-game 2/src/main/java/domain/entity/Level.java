package domain.entity;

import java.util.*;

public class Level {
    private static final int GRID_SIZE = 3;
    private static final int SECTOR_SIZE = 25;
    private static final int MIN_ROOM_SIZE = 5;
    private static final int MAX_ROOM_SIZE = 10;

    private List<Room> rooms;
    private List<Corridor> corridors;
    private int levelNumber;
    private Random random;

    public Level(int levelNumber) {
        this.levelNumber = levelNumber;
        this.rooms = new ArrayList<>();
        this.corridors = new ArrayList<>();
        this.random = new Random();
        generateLevel();
        populateRooms();
        populateItems();
        debugPrint();
    }

    private void generateLevel() {
        generateRooms();
        connectRooms();
        placeExit();
    }

    private void generateRooms() {
        for (int gy = 0; gy < GRID_SIZE; gy++) {
            for (int gx = 0; gx < GRID_SIZE; gx++) {
                int roomWidth = MIN_ROOM_SIZE + random.nextInt(MAX_ROOM_SIZE - MIN_ROOM_SIZE + 1);
                int roomHeight = MIN_ROOM_SIZE + random.nextInt(MAX_ROOM_SIZE - MIN_ROOM_SIZE + 1);

                int baseX = gx * SECTOR_SIZE + 1;
                int baseY = gy * SECTOR_SIZE + 1;

                int roomX = baseX + random.nextInt(SECTOR_SIZE - roomWidth - 1);
                int roomY = baseY + random.nextInt(SECTOR_SIZE - roomHeight - 1);

                boolean isStarting = (gx == 1 && gy == 1);
                Room room = new Room(this, levelNumber, isStarting, roomWidth, roomHeight);
                room.setPosition(roomX, roomY);
                rooms.add(room);
            }
        }
    }

    private void connectRooms() {
        List<Room> connectedRooms = new ArrayList<>();
        List<Room> unconnectedRooms = new ArrayList<>(rooms);

        // Начинаем со стартовой комнаты
        Room startRoom = rooms.stream()
                .filter(Room::isStartingRoom)
                .findFirst()
                .orElse(rooms.get(0));

        connectedRooms.add(startRoom);
        unconnectedRooms.remove(startRoom);

        Random random = new Random();

        // Соединяем комнаты пока все не будут соединены
        while (!unconnectedRooms.isEmpty()) {
            Room roomToConnect = null;
            Room nearestConnected = null;
            double minDistance = Double.MAX_VALUE;

            // Находим ближайшую несоединенную комнату к любой соединенной
            for (Room unconnected : unconnectedRooms) {
                for (Room connected : connectedRooms) {
                    double distance = unconnected.distanceTo(connected);
                    if (distance < minDistance) {
                        minDistance = distance;
                        roomToConnect = unconnected;
                        nearestConnected = connected;
                    }
                }
            }

            if (roomToConnect != null && nearestConnected != null) {
                // Создаем коридор между комнатами
                corridors.add(new Corridor(nearestConnected, roomToConnect));
                connectedRooms.add(roomToConnect);
                unconnectedRooms.remove(roomToConnect);
            }
        }

        // Добавляем дополнительные коридоры для создания петель (2 коридора на комнату в среднем)
        for (Room room : rooms) {
            int currentCorridors = countCorridorsForRoom(room);

            // Стараемся чтобы у каждой комнаты было 2 коридора
            while (currentCorridors < 2 && random.nextDouble() < 0.7) { // 70% шанс добавить второй коридор
                Room otherRoom = findSuitableRoomForAdditionalCorridor(room, connectedRooms);
                if (otherRoom != null) {
                    corridors.add(new Corridor(room, otherRoom));
                    currentCorridors++;
                }
            }
        }
    }

    private int countCorridorsForRoom(Room room) {
        int count = 0;
        for (Corridor corridor : corridors) {
            if (corridor.getFromRoom() == room || corridor.getToRoom() == room) {
                count++;
            }
        }
        return count;
    }

    private Room findSuitableRoomForAdditionalCorridor(Room currentRoom, List<Room> allRooms) {
        List<Room> suitableRooms = new ArrayList<>();
        Random random = new Random();

        for (Room otherRoom : allRooms) {
            if (otherRoom != currentRoom &&
                    countCorridorsForRoom(otherRoom) < 3 && // Не больше 3 коридоров у комнаты
                    !areRoomsConnected(currentRoom, otherRoom)) { // Еще не соединены

                double distance = currentRoom.distanceTo(otherRoom);
                if (distance < 50) { // Максимальное расстояние для дополнительного коридора
                    suitableRooms.add(otherRoom);
                }
            }
        }

        return suitableRooms.isEmpty() ? null : suitableRooms.get(random.nextInt(suitableRooms.size()));
    }

    private boolean areRoomsConnected(Room room1, Room room2) {
        for (Corridor corridor : corridors) {
            if ((corridor.getFromRoom() == room1 && corridor.getToRoom() == room2) ||
                    (corridor.getFromRoom() == room2 && corridor.getToRoom() == room1)) {
                return true;
            }
        }
        return false;
    }

    private void placeExit() {
        // Находим комнату максимально удаленную от стартовой
        Room startRoom = rooms.stream()
                .filter(Room::isStartingRoom)
                .findFirst()
                .orElse(rooms.get(0));

        Room farthestRoom = null;
        double maxDistance = 0;

        for (Room room : rooms) {
            if (room != startRoom) {
                double distance = room.distanceTo(startRoom);
                if (distance > maxDistance) {
                    maxDistance = distance;
                    farthestRoom = room;
                }
            }
        }

        if (farthestRoom != null) {
            farthestRoom.setHasExit(true);
            // Размещаем выход в центре комнаты
            farthestRoom.setExitPosition(
                    farthestRoom.getX() + farthestRoom.getWidth() / 2,
                    farthestRoom.getY() + farthestRoom.getHeight() / 2
            );

            // Убедимся, что у комнаты с выходом не больше 1 коридора
            limitCorridorsForExitRoom(farthestRoom);
        }
    }

    private void limitCorridorsForExitRoom(Room exitRoom) {
        List<Corridor> corridorsToRemove = new ArrayList<>();
        int corridorCount = countCorridorsForRoom(exitRoom);

        // Если у комнаты с выходом больше 1 коридора, удаляем лишние
        if (corridorCount > 1) {
            for (Corridor corridor : corridors) {
                if (corridor.getFromRoom() == exitRoom || corridor.getToRoom() == exitRoom) {
                    corridorsToRemove.add(corridor);
                    corridorCount--;
                    if (corridorCount <= 1) break;
                }
            }
            corridors.removeAll(corridorsToRemove);
        }
    }

    private void debugPrint() {
        System.out.println("=== Уровень " + levelNumber + " ===");
        System.out.println("Комнат: " + rooms.size());
        for (int i = 0; i < rooms.size(); i++) {
            Room r = rooms.get(i);
            System.out.printf("Комната %d: %dx%d @(%d,%d) %s%n",
                    i, r.getWidth(), r.getHeight(), r.getX(), r.getY(),
                    r.isStartingRoom() ? "(стартовая)" : "");
        }
        System.out.println("Коридоров: " + corridors.size());
    }

    private void populateRooms() {
        int totalEnemies = calculateTotalEnemies();
        int enemiesPlaced = 0;
        Random random = new Random();

        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (!room.isStartingRoom() && !room.hasExit()) { // Не добавляем врагов в стартовую комнату и комнату с выходом
                availableRooms.add(room);
            }
        }

        // Размещаем врагов равномерно по доступным комнатам
        while (enemiesPlaced < totalEnemies && !availableRooms.isEmpty()) {
            Room room = availableRooms.get(random.nextInt(availableRooms.size()));

            Enemy.EnemyType[] types = Enemy.EnemyType.values();
            Enemy.EnemyType randomType = types[random.nextInt(types.length)];
            Enemy enemy = new Enemy(randomType, levelNumber);

            // Находим валидную позицию внутри комнаты (не на стенах)
            int enemyX, enemyY;
            int attempts = 0;
            do {
                enemyX = room.getX() + 1 + random.nextInt(room.getWidth() - 2);
                enemyY = room.getY() + 1 + random.nextInt(room.getHeight() - 2);
                attempts++;
            } while (!isPositionValidForEnemy(enemyX, enemyY, room) && attempts < 10);

            if (attempts < 10) { // Если нашли валидную позицию
                enemy.setX(enemyX);
                enemy.setY(enemyY);
                room.addEnemy(enemy);
                enemiesPlaced++;
            }

            // Удаляем комнату если в ней уже достаточно врагов (макс 2-3 в комнате)
            if (room.getEnemies().size() >= 2 + random.nextInt(2)) {
                availableRooms.remove(room);
            }
        }
    }

    private int calculateTotalEnemies() {
        // Базовое количество: 5 врагов + 2 за каждые 4 уровня
        int baseEnemies = 5;
        int additionalEnemies = (levelNumber - 1) / 4 * 2;
        return baseEnemies + additionalEnemies;
    }

    private void populateItems() {
        for (Room room : rooms) {
            int itemCount = random.nextInt(2) + 1; // 1-2 предмета в комнате

            for (int i = 0; i < itemCount; i++) {
                Item.ItemType[] types = {
                        Item.ItemType.WEAPON, Item.ItemType.FOOD,
                        Item.ItemType.ELIXIR, Item.ItemType.SCROLL, Item.ItemType.TREASURE
                };
                Item.ItemType randomType = types[random.nextInt(types.length)];

                Item item = new Item(randomType, getRandomSubtypeForType(randomType));

                // Находим валидную позицию внутри комнаты
                int itemX, itemY;
                do {
                    itemX = room.getX() + 1 + random.nextInt(room.getWidth() - 2);
                    itemY = room.getY() + 1 + random.nextInt(room.getHeight() - 2);
                } while (!isPositionValidForItem(itemX, itemY, room));

                item.setPosition(itemX, itemY);
                room.addItem(item);
            }
        }
    }

    private Item.ItemSubtype getRandomSubtypeForType(Item.ItemType type) {
        switch (type) {
            case WEAPON:
                Item.ItemSubtype[] weapons = {
                        Item.ItemSubtype.SWORD, Item.ItemSubtype.DAGGER, Item.ItemSubtype.BOW
                };
                return weapons[random.nextInt(weapons.length)];
            case FOOD:
                Item.ItemSubtype[] foods = {
                        Item.ItemSubtype.BREAD, Item.ItemSubtype.MEAT
                };
                return foods[random.nextInt(foods.length)];
            case ELIXIR:
                Item.ItemSubtype[] elixirs = {
                        Item.ItemSubtype.HEALING_ELIXIR,
                        Item.ItemSubtype.STRENGTH_ELIXIR,
                        Item.ItemSubtype.AGILITY_ELIXIR
                };
                return elixirs[random.nextInt(elixirs.length)];
            case SCROLL:
                Item.ItemSubtype[] scrolls = {
                        Item.ItemSubtype.HEALTH_SCROLL,
                        Item.ItemSubtype.STRENGTH_SCROLL,
                        Item.ItemSubtype.AGILITY_SCROLL
                };
                return scrolls[random.nextInt(scrolls.length)];
            case TREASURE:
                Item.ItemSubtype[] treasures = {
                        Item.ItemSubtype.GOLD, Item.ItemSubtype.GEM
                };
                return treasures[random.nextInt(treasures.length)];
            default:
                return Item.ItemSubtype.GOLD;
        }
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public void setCorridors(List<Corridor> corridors) {
        this.corridors = corridors;
    }

    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }

    public void setRandom(Random random) {
        this.random = random;
    }

    private boolean isPositionValidForItem(int x, int y, Room room) {
        // Проверяем, что позиция не на стене и не занята другим предметом или врагом
        if (x <= room.getX() || x >= room.getX() + room.getWidth() - 1 ||
                y <= room.getY() || y >= room.getY() + room.getHeight() - 1) {
            return false;
        }

        // Проверяем, нет ли уже предмета на этой позиции
        for (Item existingItem : room.getItems()) {
            if (existingItem.getX() == x && existingItem.getY() == y) {
                return false;
            }
        }

        // Проверяем, нет ли врага на этой позиции
        for (Enemy enemy : room.getEnemies()) {
            if (enemy.getX() == x && enemy.getY() == y) {
                return false;
            }
        }

        return true;
    }

    private boolean isPositionValidForEnemy(int x, int y, Room room) {
        // Проверяем, что позиция не на стене и не слишком близко к стенам
        return x > room.getX() && x < room.getX() + room.getWidth() - 1 &&
                y > room.getY() && y < room.getY() + room.getHeight() - 1;
    }

    public List<Room> getRooms() { return Collections.unmodifiableList(rooms); }
    public List<Corridor> getCorridors() { return Collections.unmodifiableList(corridors); }
    public int getLevelNumber() { return levelNumber; }

    public Level(int levelNumber, List<Room> rooms, List<Corridor> corridors) {
        this.levelNumber = levelNumber;
        this.rooms = rooms;
        this.corridors = corridors;
        this.random = new Random();
    }
}