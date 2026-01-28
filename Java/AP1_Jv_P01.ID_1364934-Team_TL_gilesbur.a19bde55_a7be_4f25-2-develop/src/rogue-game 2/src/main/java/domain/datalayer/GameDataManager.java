package domain.datalayer;

import domain.entity.*;
import domain.entity.GameSession;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;

public class GameDataManager {
    private static final String SAVE_FILE = "game_save.json";
    private static final String SCORES_FILE = "all_scores.json";
    private static final String SAVES_DIR = "saves/";
    private Gson gson;

    public GameDataManager() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        // Создаем папку для сохранений если ее нет
        new File(SAVES_DIR).mkdirs();
    }

    public void saveGame(GameSession session, String playerName) {
        try {
            DataTransferObject dto = convertToDTO(session, playerName);
            String json = gson.toJson(dto);

            // Сохраняем в файл с timestamp для уникальности
            String timestamp = String.valueOf(System.currentTimeMillis());
            String saveFileName = SAVES_DIR + "save_" + timestamp + ".json";

            Files.write(Paths.get(saveFileName), json.getBytes());
            System.out.println("Игра сохранена: " + saveFileName);

            // Также обновляем общий файл рекордов
            updateScores(dto);

        } catch (IOException e) {
            System.err.println("Ошибка при сохранении игры: " + e.getMessage());
        }
    }

    public GameSession loadGame() {
        try {
            // Получаем список всех сохранений
            List<String> saveFiles = getSaveFiles();
            if (saveFiles.isEmpty()) {
                return null;
            }

            // Загружаем последнее сохранение
            String lastSave = saveFiles.get(saveFiles.size() - 1);
            String json = new String(Files.readAllBytes(Paths.get(lastSave)));
            DataTransferObject dto = gson.fromJson(json, DataTransferObject.class);

            return convertFromDTO(dto);
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке игры: " + e.getMessage());
            return null;
        }
    }

    public GameSession loadSpecificSave(String saveFileName) {
        try {
            String json = new String(Files.readAllBytes(Paths.get(saveFileName)));
            DataTransferObject dto = gson.fromJson(json, DataTransferObject.class);
            return convertFromDTO(dto);
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке игры: " + e.getMessage());
            return null;
        }
    }

    private List<String> getSaveFiles() {
        List<String> saveFiles = new ArrayList<>();
        File savesFolder = new File(SAVES_DIR);

        if (savesFolder.exists() && savesFolder.isDirectory()) {
            File[] files = savesFolder.listFiles((dir, name) -> name.startsWith("save_") && name.endsWith(".json"));
            if (files != null) {
                for (File file : files) {
                    saveFiles.add(file.getAbsolutePath());
                }
                // Сортируем по времени создания (по имени файла)
                saveFiles.sort(String::compareTo);
            }
        }
        return saveFiles;
    }

    private void updateScores(DataTransferObject dto) {
        try {
            List<ScoreRecord> allScores = loadAllScores();
            if (allScores == null) {
                allScores = new ArrayList<>();
            }

            // Добавляем текущий результат
            ScoreRecord currentRecord = new ScoreRecord(
                    dto.getSessionState().getPlayerName(),
                    dto.getSessionState().getCurrentLevelIndex(),
                    dto.getPlayerState().getTreasuresCollected()
            );

            allScores.add(currentRecord);

            // Сохраняем обновленные рекорды
            saveAllScores(allScores);
        } catch (Exception e) {
            System.err.println("Ошибка при обновлении рекордов: " + e.getMessage());
        }
    }

    public void saveAllScores(List<ScoreRecord> scores) {
        try {
            String json = gson.toJson(scores);
            Files.write(Paths.get(SCORES_FILE), json.getBytes());
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении рекордов: " + e.getMessage());
        }
    }

    public List<ScoreRecord> loadAllScores() {
        try {
            if (Files.exists(Paths.get(SCORES_FILE))) {
                String json = new String(Files.readAllBytes(Paths.get(SCORES_FILE)));
                return gson.fromJson(json, new com.google.gson.reflect.TypeToken<List<ScoreRecord>>(){}.getType());
            }
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке рекордов: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    public boolean hasSaveFile() {
        return !getSaveFiles().isEmpty();
    }

    public List<SaveFileInfo> getSaveFilesInfo() {
        List<SaveFileInfo> saveInfos = new ArrayList<>();
        List<String> saveFiles = getSaveFiles();

        for (String filePath : saveFiles) {
            try {
                String json = new String(Files.readAllBytes(Paths.get(filePath)));
                DataTransferObject dto = gson.fromJson(json, DataTransferObject.class);

                SaveFileInfo info = new SaveFileInfo(
                        filePath,
                        dto.getSessionState().getPlayerName(),
                        dto.getSessionState().getCurrentLevelIndex(),
                        dto.getPlayerState().getTreasuresCollected(),
                        new File(filePath).lastModified()
                );

                saveInfos.add(info);
            } catch (IOException e) {
                System.err.println("Ошибка чтения файла сохранения: " + filePath);
            }
        }

        return saveInfos;
    }

    // Класс для информации о файле сохранения
    public static class SaveFileInfo {
        private String fileName;
        private String playerName;
        private int level;
        private int treasures;
        private long timestamp;

        public SaveFileInfo(String fileName, String playerName, int level, int treasures, long timestamp) {
            this.fileName = fileName;
            this.playerName = playerName;
            this.level = level;
            this.treasures = treasures;
            this.timestamp = timestamp;
        }

        public String getFileName() { return fileName; }
        public String getPlayerName() { return playerName; }
        public int getLevel() { return level; }
        public int getTreasures() { return treasures; }
        public long getTimestamp() { return timestamp; }

        public String getFormattedTime() {
            return new java.text.SimpleDateFormat("dd.MM.yyyy HH:mm").format(new java.util.Date(timestamp));
        }
    }

    private DataTransferObject convertToDTO(GameSession session, String playerName) {
        Player player = session.getPlayer();
        Level level = session.getCurrentLevel();

        PlayerState playerState = convertPlayerToState(player);

        LevelState levelState = convertLevelToState(level);

        // Используем существующий sessionState из сессии
        GameSessionState sessionState = session.getSessionState();
        sessionState.setPlayerName(playerName);
        sessionState.setSessionDuration(System.currentTimeMillis() - sessionState.getSessionStartTime());

        sessionState.setTreasuresCollected(player.getTreasuresCollected());
        sessionState.setCurrentLevelIndex(session.getCurrentLevelIndex());

        List<ScoreRecord> allScores = loadAllScores();

        return new DataTransferObject(playerState, levelState, allScores, sessionState);
    }

    private GameSession convertFromDTO(DataTransferObject dto) {
        PlayerState playerState = dto.getPlayerState();
        LevelState levelState = dto.getLevelState();
        GameSessionState sessionState = dto.getSessionState();

        // Восстановление игрока
        Player player = convertStateToPlayer(playerState);

        // Восстановление уровня
        Level level = convertStateToLevel(levelState, sessionState.getCurrentLevelIndex());

        // Создание сессии с восстановленным sessionState
        GameSession session = new GameSession(player, sessionState.getCurrentLevelIndex(), level);
        session.setSessionState(sessionState);

        saveAllScores(dto.getScoreRecords());

        return session;
    }

    private PlayerState convertPlayerToState(Player player) {
        ItemState weaponState = null;
        if (player.getEquippedWeapon() != null) {
            weaponState = convertItemToState(player.getEquippedWeapon());
        }

        return new PlayerState(
                player.getMaxHealth(),
                player.getHealth(),
                player.getAgility(),
                player.getStrength(),
                // Эти поля нужно добавить в Character
                0, 0, 0, // temporary stats
                player.getX(),
                player.getY(),
                player.getTreasuresCollected(),
                weaponState,
                convertBackpackToState(player.getBackpack()),
                false // isSleeping
        );
    }

    private Player convertStateToPlayer(PlayerState state) {
        Player player = new Player(
                state.getMaxHealth(),
                state.getHealth(),
                state.getAgility(),
                state.getStrength(),
                null // session
        );

        // Восстанавливаем временные характеристики
//        player.setTemporaryStrength(state.getTemporaryStrength());
//        player.setTemporaryAgility(state.getTemporaryAgility());
//        player.setTemporaryMaxHealth(state.getTemporaryMaxHealth());

        player.setX(state.getX());
        player.setY(state.getY());

        // Восстанавливаем сокровища
        player.setTreasuresCollected(state.getTreasuresCollected());

        // Восстанавливаем инвентарь
        if (state.getEquippedWeapon() != null) {
            Item weapon = convertStateToItem(state.getEquippedWeapon());
            player.setEquippedWeapon(weapon);
        }

        // Восстанавливаем рюкзак
        Backpack backpack = convertStateToBackpack(state.getBackpack());
        player.setBackpack(backpack);

        // Восстанавливаем состояние сна
        if (state.isSleeping()) {
            player.setSleeping(true); // Нужно добавить этот метод если используется
        }

        return player;
    }

    private BackpackState convertBackpackToState(Backpack backpack) {
        BackpackState state = new BackpackState();

        for (Item item : backpack.getItemsByType(Item.ItemType.WEAPON)) {
            state.getWeapons().add(convertItemToState(item));
        }
        for (Item item : backpack.getItemsByType(Item.ItemType.FOOD)) {
            state.getFood().add(convertItemToState(item));
        }
        for (Item item : backpack.getItemsByType(Item.ItemType.ELIXIR)) {
            state.getElixirs().add(convertItemToState(item));
        }
        for (Item item : backpack.getItemsByType(Item.ItemType.SCROLL)) {
            state.getScrolls().add(convertItemToState(item));
        }
        for (Item item : backpack.getItemsByType(Item.ItemType.TREASURE)) {
            state.getTreasures().add(convertItemToState(item));
        }

        return state;
    }

    private Backpack convertStateToBackpack(BackpackState state) {
        Backpack backpack = new Backpack();

        for (ItemState itemState : state.getWeapons()) {
            Item item = convertStateToItem(itemState);
            backpack.addItem(item);
        }
        for (ItemState itemState : state.getFood()) {
            Item item = convertStateToItem(itemState);
            backpack.addItem(item);
        }
        for (ItemState itemState : state.getElixirs()) {
            Item item = convertStateToItem(itemState);
            backpack.addItem(item);
        }
        for (ItemState itemState : state.getScrolls()) {
            Item item = convertStateToItem(itemState);
            backpack.addItem(item);
        }
        for (ItemState itemState : state.getTreasures()) {
            Item item = convertStateToItem(itemState);
            backpack.addItem(item);
        }

        return backpack;
    }

    private ItemState convertItemToState(Item item) {
        return new ItemState(
                item.getType().name(),
                item.getSubtype().name(),
                item.getHealthEffect(),
                item.getMaxHealthEffect(),
                item.getAgilityEffect(),
                item.getStrengthEffect(),
                item.getValue(),
                item.getX(),
                item.getY()
        );
    }

    private Item convertStateToItem(ItemState state) {
        Item.ItemType type = Item.ItemType.valueOf(state.getType());
        Item.ItemSubtype subtype = Item.ItemSubtype.valueOf(state.getSubtype());

        Item item = new Item(type, subtype);
        item.setHealthEffect(state.getHealthEffect());
        item.setMaxHealthEffect(state.getMaxHealthEffect());
        item.setAgilityEffect(state.getAgilityEffect());
        item.setStrengthEffect(state.getStrengthEffect());
        item.setValue(state.getValue());
        item.setPosition(state.getX(), state.getY());

        return item;
    }

    private LevelState convertLevelToState(Level level) {
        LevelState state = new LevelState();
        state.setLevelNumber(level.getLevelNumber());

        // Конвертация комнат
        for (Room room : level.getRooms()) {
            state.getRooms().add(convertRoomToState(room));
        }

        // Конвертация коридоров
        for (int i = 0; i < level.getCorridors().size(); i++) {
            Corridor corridor = level.getCorridors().get(i);
            state.getCorridors().add(convertCorridorToState(corridor, level.getRooms()));
        }

        return state;
    }

    private RoomState convertRoomToState(Room room) {
        RoomState state = new RoomState();
        state.setLevelNumber(room.getLevel().getLevelNumber());
        state.setWidth(room.getWidth());
        state.setHeight(room.getHeight());
        state.setX(room.getX());
        state.setY(room.getY());
        state.setHasExit(room.hasExit());
        state.setStartingRoom(room.isStartingRoom());

        if (room.hasExit()) {
            state.setExitPosition(new PositionState(
                    room.getExitPosition().getX(),
                    room.getExitPosition().getY()
            ));
        }

        // Конвертация предметов
        for (Item item : room.getItems()) {
            state.getItems().add(convertItemToState(item));
        }

        // Конвертация врагов
        for (Enemy enemy : room.getEnemies()) {
            state.getEnemies().add(convertEnemyToState(enemy));
        }

        return state;
    }

    private EnemyState convertEnemyToState(Enemy enemy) {
        return new EnemyState(
                enemy.getType().name(),
                enemy.getHostility().name(),
                enemy.getMaxHealth(),
                enemy.getHealth(),
                enemy.getAgility(),
                enemy.getStrength(),
                enemy.getX(),
                enemy.getY(),
                enemy.isResting(),
                enemy.isInvisible(),
                false, // firstStrike
                enemy.isInCombat()
        );
    }

    private Enemy convertStateToEnemy(EnemyState state) {
        Enemy.EnemyType type = Enemy.EnemyType.valueOf(state.getType());
        Enemy.Hostility hostility = Enemy.Hostility.valueOf(state.getHostility());

        Enemy enemy = new Enemy(type, 1); // difficulty level
        enemy.setMaxHealth(state.getMaxHealth());
        enemy.setHealth(state.getHealth());
        enemy.setAgility(state.getAgility());
        enemy.setStrength(state.getStrength());
        enemy.setX(state.getX());
        enemy.setY(state.getY());
//        enemy.setResting(state.isResting());
//        enemy.setInvisible(state.isInvisible());
        enemy.setInCombat(state.isInCombat());

        return enemy;
    }

    private CorridorState convertCorridorToState(Corridor corridor, List<Room> rooms) {
        CorridorState state = new CorridorState();

        // Конвертация пути
        for (Position pos : corridor.getPath()) {
            state.getPath().add(new PositionState(pos.getX(), pos.getY()));
        }

        // Находим индексы комнат
        state.setFromRoomIndex(rooms.indexOf(corridor.getFromRoom()));
        state.setToRoomIndex(rooms.indexOf(corridor.getToRoom()));

        return state;
    }

    private Level convertStateToLevel(LevelState state, int levelNumber) {
        Level level = new Level(levelNumber, new ArrayList<>(), new ArrayList<>());

        List<Room> rooms = new ArrayList<>();
        for (RoomState roomState : state.getRooms()) {
            rooms.add(convertStateToRoom(roomState, level));
        }

        List<Corridor> corridors = new ArrayList<>();
        for (CorridorState corridorState : state.getCorridors()) {
            corridors.add(convertStateToCorridor(corridorState, rooms));
        }

        level.setRooms(rooms);
        level.setCorridors(corridors);

        return level;
    }

    private Room convertStateToRoom(RoomState state, Level level) {
        Room room = new Room(level, state.getLevelNumber(), state.isStartingRoom(),
                state.getWidth(), state.getHeight());
        room.setPosition(state.getX(), state.getY());
        room.setHasExit(state.isHasExit());

        if (state.isHasExit()) {
            room.setExitPosition(state.getExitPosition().getX(),
                    state.getExitPosition().getY());
        }

        for (ItemState itemState : state.getItems()) {
            Item item = convertStateToItem(itemState);
            room.addItem(item);
        }

        for (EnemyState enemyState : state.getEnemies()) {
            Enemy enemy = convertStateToEnemy(enemyState);
            room.addEnemy(enemy);
        }

        return room;
    }
    private Corridor convertStateToCorridor(CorridorState state, List<Room> rooms) {
        Room fromRoom = rooms.get(state.getFromRoomIndex());
        Room toRoom = rooms.get(state.getToRoomIndex());

        return new Corridor(fromRoom, toRoom);
    }

    public List<GameSessionState> loadAllStatistics() {
        List<GameSessionState> allStats = new ArrayList<>();

        List<String> saveFiles = getSaveFiles();
        for (String saveFile : saveFiles) {
            try {
                String json = new String(Files.readAllBytes(Paths.get(saveFile)));
                DataTransferObject dto = gson.fromJson(json, DataTransferObject.class);
                if (dto.getSessionState() != null) {
                    allStats.add(dto.getSessionState());
                }
            } catch (IOException e) {
                System.err.println("Ошибка загрузки статистики из файла: " + saveFile);
            }
        }

        return allStats;
    }

    public List<ScoreRecord> getAllSaves() {
        return loadAllScores();
    }

    public GameSession loadSpecificSave(int index) {
        try {
            List<String> saveFiles = getSaveFiles();
            if (saveFiles != null && index < saveFiles.size()) {
                return loadSpecificSave(saveFiles.get(index));
            }
        } catch (Exception e) {
            System.err.println("Ошибка загрузки конкретного сохранения: " + e.getMessage());
        }
        return null;
    }
}