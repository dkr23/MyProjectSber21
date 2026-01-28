package presentation;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import domain.datalayer.GameSessionState;
import domain.entity.*;
import domain.entity.Item;
import java.lang.Character;
import domain.FogOfWarManager;
import domain.entity.Item.ItemType;

import java.io.IOException;
import java.util.List;

public class GameWindow {
    private final Screen screen;
    private final TextGraphics textGraphics;

    private static final TextColor WALL_COLOR = TextColor.ANSI.WHITE;
    private static final TextColor FLOOR_COLOR = TextColor.ANSI.BLACK;
    private static final TextColor PLAYER_COLOR = TextColor.ANSI.GREEN;
    private static final TextColor ENEMY_COLOR = TextColor.ANSI.RED;
    private static final TextColor ITEM_COLOR = TextColor.ANSI.YELLOW;
    private static final TextColor EXIT_COLOR = TextColor.ANSI.CYAN;
    private static final TextColor CORRIDOR_COLOR = TextColor.ANSI.BLACK;
    private static final TextColor FOG_COLOR = TextColor.ANSI.BLACK;
    private static final TextColor EXPLORED_COLOR = TextColor.ANSI.BLUE;
    private static final TextColor UI_COLOR = TextColor.ANSI.WHITE;
    private static final TextColor UI_BG_COLOR = TextColor.ANSI.BLUE;

    // Цвета для разных типов врагов
    private static final TextColor ZOMBIE_COLOR = TextColor.ANSI.GREEN;
    private static final TextColor VAMPIRE_COLOR = TextColor.ANSI.RED;
    private static final TextColor GHOST_COLOR = TextColor.ANSI.WHITE;
    private static final TextColor OGRE_COLOR = TextColor.ANSI.YELLOW;
    private static final TextColor SNAKE_MAGE_COLOR = TextColor.ANSI.WHITE;

    public GameWindow(Screen screen) {
        this.screen = screen;
        this.textGraphics = screen.newTextGraphics();
    }

    public void render(GameSession session) throws IOException {
        screen.clear();
        renderMap(session);
        renderUI(session);
        screen.refresh();
    }

    private void renderMap(GameSession session) {
        Player player = session.getPlayer();
        int playerX = player.getX();
        int playerY = player.getY();
        FogOfWarManager fogManager = session.getFogOfWarManager();

        TerminalSize size = screen.getTerminalSize();

        // Центрируем камеру на игроке
        int cameraX = playerX - size.getColumns() / 2;
        int cameraY = playerY - (size.getRows() - 4) / 2;

        // Рендерим все исследованные комнаты (они всегда видны после посещения)
        for (Room room : session.getCurrentLevel().getRooms()) {
            if (fogManager.isRoomExplored(room)) {
                renderFullyExploredRoom(room, cameraX, cameraY, session);
            } else {
                // Для неисследованных комнат рендерим только то, что видно в радиусе 6 клеток
                renderUnexploredRoom(room, cameraX, cameraY, session, fogManager);
            }
        }

        // Рендерим коридоры
        for (Corridor corridor : session.getCurrentLevel().getCorridors()) {
            renderCorridorWithFog(corridor, cameraX, cameraY, session, fogManager);
        }

        // Рендерим игрока (всегда видим)
        int screenPlayerX = size.getColumns() / 2;
        int screenPlayerY = (size.getRows() - 4) / 2;
        textGraphics.setForegroundColor(PLAYER_COLOR);
        putStringSafe(screenPlayerX, screenPlayerY, "P");
    }

    private void renderFullyExploredRoom(Room room, int cameraX, int cameraY, GameSession session) {
        TerminalSize size = screen.getTerminalSize();

        for (int y = room.getY(); y < room.getY() + room.getHeight(); y++) {
            for (int x = room.getX(); x < room.getX() + room.getWidth(); x++) {
                int screenX = x - cameraX;
                int screenY = y - cameraY;

                if (screenX >= 0 && screenX < size.getColumns() &&
                        screenY >= 2 && screenY < size.getRows() - 3) {

                    if (x == room.getX() || x == room.getX() + room.getWidth() - 1 ||
                            y == room.getY() || y == room.getY() + room.getHeight() - 1) {
                        // Стены исследованной комнаты
                        textGraphics.setForegroundColor(WALL_COLOR);
                        putStringSafe(screenX, screenY, "#");
                    } else {
                        // Пол исследованной комнаты
                        textGraphics.setForegroundColor(FLOOR_COLOR);
                        putStringSafe(screenX, screenY, ".");
                    }
                }
            }
        }

        // Рендерим содержимое исследованной комнаты
        renderRoomContents(room, cameraX, cameraY, session);
    }

    private void renderUnexploredRoom(Room room, int cameraX, int cameraY,
                                      GameSession session, FogOfWarManager fogManager) {
        TerminalSize size = screen.getTerminalSize();

        for (int y = room.getY(); y < room.getY() + room.getHeight(); y++) {
            for (int x = room.getX(); x < room.getX() + room.getWidth(); x++) {
                int screenX = x - cameraX;
                int screenY = y - cameraY;

                if (screenX >= 0 && screenX < size.getColumns() &&
                        screenY >= 2 && screenY < size.getRows() - 3) {

                    boolean isVisible = fogManager.isPositionVisible(x, y);

                    if (isVisible) {
                        // Видимая область в радиусе 6 клеток
                        if (x == room.getX() || x == room.getX() + room.getWidth() - 1 ||
                                y == room.getY() || y == room.getY() + room.getHeight() - 1) {
                            textGraphics.setForegroundColor(WALL_COLOR);
                            putStringSafe(screenX, screenY, "#");
                        } else {
                            textGraphics.setForegroundColor(FLOOR_COLOR);
                            putStringSafe(screenX, screenY, ".");
                        }
                    }
                    // Невидимые области не рендерятся
                }
            }
        }

        // Рендерим содержимое комнаты только для видимых позиций
        renderVisibleRoomContents(room, cameraX, cameraY, session, fogManager);
    }

    private void renderRoomContents(Room room, int cameraX, int cameraY, GameSession session) {
        TerminalSize size = screen.getTerminalSize();

        // Выход
        if (room.hasExit()) {
            Position exit = room.getExitPosition();
            int screenX = exit.getX() - cameraX;
            int screenY = exit.getY() - cameraY;
            if (screenX >= 0 && screenX < size.getColumns() &&
                    screenY >= 2 && screenY < size.getRows() - 3) {
                textGraphics.setForegroundColor(EXIT_COLOR);
                putStringSafe(screenX, screenY, "E");
            }
        }

        // Предметы
        for (Item item : room.getItems()) {
            int screenX = item.getX() - cameraX;
            int screenY = item.getY() - cameraY;
            if (screenX >= 0 && screenX < size.getColumns() &&
                    screenY >= 2 && screenY < size.getRows() - 3) {
                textGraphics.setForegroundColor(ITEM_COLOR);
                putStringSafe(screenX, screenY, String.valueOf(getItemSymbol(item)));
            }
        }

        // Враги
        for (Enemy enemy : room.getEnemies()) {
            int screenX = enemy.getX() - cameraX;
            int screenY = enemy.getY() - cameraY;
            if (screenX >= 0 && screenX < size.getColumns() &&
                    screenY >= 2 && screenY < size.getRows() - 3) {
                TextColor enemyColor = getEnemyColor(enemy);
                textGraphics.setForegroundColor(enemyColor);
                putStringSafe(screenX, screenY, String.valueOf(getEnemySymbol(enemy)));
            }
        }
    }

    private void renderVisibleRoomContents(Room room, int cameraX, int cameraY,
                                           GameSession session, FogOfWarManager fogManager) {
        TerminalSize size = screen.getTerminalSize();

        // Выход (только если видим)
        if (room.hasExit()) {
            Position exit = room.getExitPosition();
            int screenX = exit.getX() - cameraX;
            int screenY = exit.getY() - cameraY;
            if (screenX >= 0 && screenX < size.getColumns() &&
                    screenY >= 2 && screenY < size.getRows() - 3 &&
                    fogManager.isPositionVisible(exit.getX(), exit.getY())) {
                textGraphics.setForegroundColor(EXIT_COLOR);
                putStringSafe(screenX, screenY, "E");
            }
        }

        // Предметы (только если видим)
        for (Item item : room.getItems()) {
            int screenX = item.getX() - cameraX;
            int screenY = item.getY() - cameraY;
            if (screenX >= 0 && screenX < size.getColumns() &&
                    screenY >= 2 && screenY < size.getRows() - 3 &&
                    fogManager.isPositionVisible(item.getX(), item.getY())) {
                textGraphics.setForegroundColor(ITEM_COLOR);
                putStringSafe(screenX, screenY, String.valueOf(getItemSymbol(item)));
            }
        }

        // Враги (только если видим)
        for (Enemy enemy : room.getEnemies()) {
            int screenX = enemy.getX() - cameraX;
            int screenY = enemy.getY() - cameraY;
            if (screenX >= 0 && screenX < size.getColumns() &&
                    screenY >= 2 && screenY < size.getRows() - 3 &&
                    fogManager.isPositionVisible(enemy.getX(), enemy.getY())) {
                TextColor enemyColor = getEnemyColor(enemy);
                textGraphics.setForegroundColor(enemyColor);
                putStringSafe(screenX, screenY, String.valueOf(getEnemySymbol(enemy)));
            }
        }
    }

    private void renderCorridorWithFog(Corridor corridor, int cameraX, int cameraY,
                                       GameSession session, FogOfWarManager fogManager) {
        TerminalSize size = screen.getTerminalSize();

        for (Position pos : corridor.getPath()) {
            int screenX = pos.getX() - cameraX;
            int screenY = pos.getY() - cameraY;

            if (screenX >= 0 && screenX < size.getColumns() &&
                    screenY >= 2 && screenY < size.getRows() - 3) {

                if (fogManager.isPositionVisible(pos.getX(), pos.getY())) {
                    // Видимый коридор
                    textGraphics.setForegroundColor(CORRIDOR_COLOR);
                    putStringSafe(screenX, screenY, ".");
                } else {
                    // Проверяем, исследован ли коридор (через ближайшие комнаты)
                    boolean isExplored = false;
                    for (Room room : session.getCurrentLevel().getRooms()) {
                        if (fogManager.isRoomExplored(room) &&
                                Math.abs(pos.getX() - room.getCenterX()) <= 10 &&
                                Math.abs(pos.getY() - room.getCenterY()) <= 10) {
                            isExplored = true;
                            break;
                        }
                    }

                    if (isExplored) {
                        textGraphics.setForegroundColor(FOG_COLOR);
                        putStringSafe(screenX, screenY, ".");
                    }
                }
            }
        }
    }

    private void renderUI(GameSession session) {
        Player player = session.getPlayer();
        TerminalSize size = screen.getTerminalSize();

        // Верхняя панель статуса
        textGraphics.setBackgroundColor(UI_BG_COLOR);
        textGraphics.setForegroundColor(UI_COLOR);

        // Заполняем прямоугольник пробелами
        for (int y = 0; y < 2; y++) {
            for (int x = 0; x < size.getColumns(); x++) {
                textGraphics.setCharacter(x, y, ' ');
            }
        }

        String status = String.format("HP: %d/%d | STR: %d | AGI: %d | Lvl: %d | Gold: %d",
                player.getHealth(), player.getMaxHealth(),
                player.getStrength(), player.getAgility(),
                session.getCurrentLevelIndex(), player.getTreasuresCollected());

        // Центрируем статус
        int statusX = Math.max(1, (size.getColumns() - status.length()) / 2);
        textGraphics.putString(statusX, 0, status);

        String inventory = "Weapon: " + (player.getEquippedWeapon() != null ?
                player.getEquippedWeapon().getName() : "None") +
                " | Items: " + player.getBackpack().getAllItems().size();

        // Центрируем инвентарь
        int inventoryX = Math.max(1, (size.getColumns() - inventory.length()) / 2);
        textGraphics.putString(inventoryX, 1, inventory);

        // Нижняя панель управления
        int bottomY = size.getRows() - 1;
        for (int x = 0; x < size.getColumns(); x++) {
            textGraphics.setCharacter(x, bottomY, ' ');
        }

        String controls = "WASD/Arrows:Move  H:Weapon  J:Food  K:Elixir  E:Scroll  P:Scores  Q:Quit";

        // Центрируем управление
        int controlsX = Math.max(1, (size.getColumns() - controls.length()) / 2);
        textGraphics.putString(controlsX, bottomY, controls);

        // Легенда внизу
        String legend = "Легенда: P-Игрок  E-Выход  W-Оружие  F-Еда  E-Зелье  S-Свиток  T-Сокровище";
        int legendX = Math.max(1, (size.getColumns() - legend.length()) / 2);
        textGraphics.putString(legendX, bottomY - 1, legend);

        String enemyLegend = "Враги: z-Зомби  v-Вампир  g-Призрак  O-Огр  s-Змей-маг";
        int enemyLegendX = Math.max(1, (size.getColumns() - enemyLegend.length()) / 2);
        textGraphics.putString(enemyLegendX, bottomY - 2, enemyLegend);
    }

    // Получение статистики предмета для отображения
    private String getItemStats(Item item) {
        switch (item.getSubtype()) {
            case SWORD:
            case DAGGER:
            case BOW:
                return "Урон: " + item.getStrengthEffect();
            case BREAD:
            case MEAT:
                return "Восст. HP: " + item.getHealthEffect();
            case HEALING_ELIXIR:
                return "Восст. HP: " + item.getHealthEffect() + ", Макс.HP: +" + item.getMaxHealthEffect();
            case STRENGTH_ELIXIR:
                return "Сила: +" + item.getStrengthEffect();
            case AGILITY_ELIXIR:
                return "Ловкость: +" + item.getAgilityEffect();
            case HEALTH_SCROLL:
                return "Макс.HP: +" + item.getMaxHealthEffect();
            case STRENGTH_SCROLL:
                return "Сила: +" + item.getStrengthEffect();
            case AGILITY_SCROLL:
                return "Ловкость: +" + item.getAgilityEffect();
            case GOLD:
            case GEM:
                return "Ценность: " + item.getValue();
            default:
                return "Неизвестно";
        }
    }

    public Item showItemSelection(Player player, List<Item> items, String prompt) {
        try {
            screen.clear();
            textGraphics.setForegroundColor(UI_COLOR);
            textGraphics.setBackgroundColor(UI_BG_COLOR);

            // Очищаем экран
            TerminalSize size = screen.getTerminalSize();
            for (int y = 0; y < size.getRows(); y++) {
                for (int x = 0; x < size.getColumns(); x++) {
                    textGraphics.setCharacter(x, y, ' ');
                }
            }

            int centerX = size.getColumns() / 2;
            textGraphics.putString(centerX - prompt.length() / 2, 2, prompt);

            // Сортируем предметы по приоритету
            List<Item> sortedItems = items.stream()
                    .sorted((item1, item2) -> compareItems(item1, item2))
                    .collect(java.util.stream.Collectors.toList());

            for (int i = 0; i < sortedItems.size() && i < 9; i++) {
                Item item = sortedItems.get(i);
                String itemText = String.format("%d. %s %s", i + 1, getItemSymbol(item), item.getName());

                // Добавляем информацию о качестве предмета
                String stats = getItemStats(item);
                itemText += " - " + stats;

                // Помечаем текущее экипированное оружие
                if (item.getType() == ItemType.WEAPON && player.getEquippedWeapon() != null &&
                        item.equals(player.getEquippedWeapon())) {
                    itemText += " (Экипировано)";
                }

                textGraphics.putString(5, 4 + i, itemText);
            }

            if (sortedItems.size() > 9) {
                textGraphics.putString(5, 14, "Показаны только первые 9 предметов");
            }

            textGraphics.putString(5, size.getRows() - 2,
                    "Нажмите цифру для выбора или ESC для отмены");

            screen.refresh();

            // Ожидание выбора
            while (true) {
                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == com.googlecode.lanterna.input.KeyType.Escape) {
                    return null; // Отмена выбора
                }
                else if (key.getKeyType() == com.googlecode.lanterna.input.KeyType.Character) {
                    char selection = key.getCharacter();
                    if (selection >= '1' && selection <= '9') {
                        int index = java.lang.Character.getNumericValue(selection) - 1;
                        if (index < sortedItems.size()) {
                            return sortedItems.get(index); // Возвращаем выбранный предмет
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Метод для сравнения предметов по приоритету (зелья > оружие > остальное)
    private int compareItems(Item item1, Item item2) {
        int priority1 = getItemPriority(item1);
        int priority2 = getItemPriority(item2);

        if (priority1 != priority2) {
            return Integer.compare(priority2, priority1); // Высший приоритет сначала
        }

        // Для зелий сортируем по силе восстановления
        if (item1.getType() == Item.ItemType.ELIXIR && item2.getType() == Item.ItemType.ELIXIR) {
            return Integer.compare(item2.getHealthEffect() + item2.getMaxHealthEffect(),
                    item1.getHealthEffect() + item1.getMaxHealthEffect());
        }

        // Для оружия сортируем по урону
        if (item1.getType() == Item.ItemType.WEAPON && item2.getType() == Item.ItemType.WEAPON) {
            return Integer.compare(item2.getStrengthEffect(), item1.getStrengthEffect());
        }

        // Для еды сортируем по восстановлению HP
        if (item1.getType() == Item.ItemType.FOOD && item2.getType() == Item.ItemType.FOOD) {
            return Integer.compare(item2.getHealthEffect(), item1.getHealthEffect());
        }

        // По умолчанию сортируем по имени
        return item1.getName().compareTo(item2.getName());
    }

    // Приоритет предметов (зелья > оружие > остальное)
    private int getItemPriority(Item item) {
        switch (item.getType()) {
            case ELIXIR: return 6;   // Высший приоритет - зелья
            case WEAPON: return 5;   // Затем оружие
            case FOOD: return 4;
            case SCROLL: return 3;
            case TREASURE: return 2;
            default: return 1;
        }
    }

    public void showBattleResult(String message) {
        try {
            screen.clear();
            TextGraphics tg = screen.newTextGraphics();
            tg.setForegroundColor(TextColor.ANSI.WHITE);

            TerminalSize size = screen.getTerminalSize();
            int centerX = size.getColumns() / 2;
            int centerY = size.getRows() / 2;

            tg.putString(centerX - message.length() / 2, centerY, message);
            tg.putString(centerX - 15, centerY + 2, "Нажмите любую клавишу для продолжения");

            screen.refresh();
            screen.readInput();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showHighScores(List<ScoreRecord> scores) {
        try {
            screen.clear();
            textGraphics.setForegroundColor(UI_COLOR);

            String title = "ТАБЛИЦА РЕКОРДОВ";
            int centerX = screen.getTerminalSize().getColumns() / 2;
            textGraphics.putString(centerX - title.length() / 2, 2, title);

            if (scores.isEmpty()) {
                String noScores = "Рекордов пока нет!";
                textGraphics.putString(centerX - noScores.length() / 2, 6, noScores);
            } else {
                for (int i = 0; i < scores.size(); i++) {
                    ScoreRecord record = scores.get(i);
                    String scoreLine = String.format("%2d. %s - Ур.%d, Сокр.%d",
                            i + 1, record.getPlayerName(), record.getLevel(), record.getTreasures());
                    textGraphics.putString(centerX - scoreLine.length() / 2, 6 + i, scoreLine);
                }
            }

            textGraphics.putString(centerX - 15, screen.getTerminalSize().getRows() - 2,
                    "Нажмите любую клавишу для продолжения");

            screen.refresh();
            screen.readInput(); // Ждем нажатия клавиши
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showGameOver(GameSession session) {
        try {
            screen.clear();
            textGraphics.setForegroundColor(UI_COLOR);

            String gameOver = "ИГРА ОКОНЧЕНА";
            String score = String.format("Ваш результат: Ур.%d, Сокр.%d",
                    session.getCurrentLevelIndex(), session.getPlayer().getTreasuresCollected());

            int centerX = screen.getTerminalSize().getColumns() / 2;
            textGraphics.putString(centerX - gameOver.length() / 2, 5, gameOver);
            textGraphics.putString(centerX - score.length() / 2, 7, score);

            textGraphics.putString(centerX - 15, 10, "Введите имя для таблицы рекордов:");
            screen.refresh();

            // Логика ввода имени
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void handleItemSelection(Player player, Item selectedItem) {
        try {
            screen.clear();
            textGraphics.setForegroundColor(UI_COLOR);
            textGraphics.setBackgroundColor(UI_BG_COLOR);

            TerminalSize size = screen.getTerminalSize();

            // Очищаем экран
            for (int y = 0; y < size.getRows(); y++) {
                for (int x = 0; x < size.getColumns(); x++) {
                    textGraphics.setCharacter(x, y, ' ');
                }
            }

            String message;
            boolean success = false;

            switch (selectedItem.getType()) {
                case WEAPON:
                    if (player.getEquippedWeapon() != null) {
                        player.dropWeapon();
                    }
                    player.setEquippedWeapon(selectedItem);
                    player.getBackpack().removeItem(selectedItem);
                    message = "Оружие экипировано: " + selectedItem.getName();
                    success = true;
                    break;

                case FOOD:
                case ELIXIR:
                case SCROLL:
                    player.useItem(selectedItem);
                    message = "Использован: " + selectedItem.getName();
                    success = true;
                    break;

                default:
                    message = "Этот предмет нельзя использовать напрямую";
                    break;
            }

            // Выводим сообщение
            int centerX = size.getColumns() / 2;
            textGraphics.putString(centerX - message.length() / 2, size.getRows() / 2, message);

            if (success) {
                // Обновляем статистику игрока
                String stats = String.format("HP: %d/%d | STR: %d | AGI: %d",
                        player.getHealth(), player.getMaxHealth(),
                        player.getStrength(), player.getAgility());
                textGraphics.putString(centerX - stats.length() / 2, size.getRows() / 2 + 2, stats);
            }

            textGraphics.putString(centerX - 15, size.getRows() - 2,
                    "Нажмите любую клавишу для продолжения");

            screen.refresh();
            screen.readInput(); // Ждем нажатия клавиши

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showFullStatistics(List<GameSessionState> allSessions) {
        try {
            screen.clear();
            textGraphics.setForegroundColor(UI_COLOR);
            textGraphics.setBackgroundColor(UI_BG_COLOR);

            TerminalSize size = screen.getTerminalSize();

            // Очистка экрана
            for (int y = 0; y < size.getRows(); y++) {
                for (int x = 0; x < size.getColumns(); x++) {
                    textGraphics.setCharacter(x, y, ' ');
                }
            }

            String title = "ПОЛНАЯ СТАТИСТИКА ВСЕХ ПРОХОЖДЕНИЙ";
            int centerX = size.getColumns() / 2;
            textGraphics.putString(centerX - title.length() / 2, 1, title);

            if (allSessions.isEmpty()) {
                String noStats = "Статистика пока не собрана! Сыграйте несколько игр.";
                textGraphics.putString(centerX - noStats.length() / 2, 5, noStats);
            } else {
                // Сортируем по количеству сокровищ (по убыванию)
                allSessions.sort((s1, s2) -> Integer.compare(s2.getTreasuresCollected(), s1.getTreasuresCollected()));

                // Заголовки колонок
                String headers = "МЕСТО ИГРОК     УР  СОКР ВРАГ ЕДА ЗЕЛЬ СВИТ АТАК ПРОПУЩ ШАГИ  ВРЕМЯ";
                textGraphics.putString(2, 3, headers);

                for (int i = 0; i < allSessions.size() && i < 15; i++) {
                    GameSessionState stats = allSessions.get(i);
                    String duration = formatDuration(stats.getSessionDuration());
                    String statLine = String.format("%2d. %-10s %2d %4d %4d %3d %4d %4d %4d %6d %4d %s",
                            i + 1,
                            stats.getPlayerName(),
                            stats.getCurrentLevelIndex(),
                            stats.getTreasuresCollected(),
                            stats.getEnemiesDefeated(),
                            stats.getFoodConsumed(),
                            stats.getElixirsConsumed(),
                            stats.getScrollsUsed(),
                            stats.getAttacksMade(),
                            stats.getAttacksReceived(),
                            stats.getStepsTaken(),
                            duration);

                    textGraphics.putString(2, 5 + i, statLine);
                }
            }

            textGraphics.putString(centerX - 15, size.getRows() - 2,
                    "Нажмите любую клавишу для возврата");

            screen.refresh();
            screen.readInput();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String formatDuration(long durationMs) {
        long seconds = durationMs / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    private char getItemSymbol(Item item) {
        switch (item.getType()) {
            case WEAPON: return 'W';
            case FOOD: return 'F';
            case ELIXIR: return 'E';
            case SCROLL: return 'S';
            case TREASURE: return 'T';
            default: return '?';
        }
    }

    private char getEnemySymbol(Enemy enemy) {
        switch (enemy.getType()) {
            case ZOMBIE: return 'z';
            case VAMPIRE: return 'v';
            case GHOST: return 'g';
            case OGRE: return 'O';
            case SNAKE_MAGE: return 's';
            default: return 'E';
        }
    }

    private TextColor getEnemyColor(Enemy enemy) {
        switch (enemy.getType()) {
            case ZOMBIE: return ZOMBIE_COLOR;
            case VAMPIRE: return VAMPIRE_COLOR;
            case GHOST: return GHOST_COLOR;
            case OGRE: return OGRE_COLOR;
            case SNAKE_MAGE: return SNAKE_MAGE_COLOR;
            default: return ENEMY_COLOR;
        }
    }

    private void putStringSafe(int x, int y, String text) {
        TerminalSize size = screen.getTerminalSize();
        if (x >= 0 && x < size.getColumns() && y >= 0 && y < size.getRows()) {
            textGraphics.putString(x, y, text);
        }
    }
}