package domain;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import domain.datalayer.GameDataManager;
import domain.datalayer.GameSessionState;
import domain.entity.*;
import presentation.GameWindow;
import presentation.MainMenu;

import java.io.IOException;
import java.lang.Character;
import java.util.List;
import java.util.ArrayList;

public class Game {
    private GameSession session;
    private Screen screen;
    private GameWindow window;
    private HighScoreManager scoreManager;
    private GameDataManager dataManager;

    public void start() {
        try {
            // Инициализация терминала
            Terminal terminal = new DefaultTerminalFactory().createTerminal();
            screen = new TerminalScreen(terminal);
            screen.startScreen();

            dataManager = new GameDataManager();
            scoreManager = new HighScoreManager();

            // Показываем главное меню
            MainMenu mainMenu = new MainMenu(screen);
            session = mainMenu.show();

            if (session != null) {
                Player player = session.getPlayer();
                player.setSession(session);

                window = new GameWindow(screen);
                System.out.println("Игра успешно запущена");
                gameLoop();
            }

        } catch (Exception e) {
            System.err.println("Критическая ошибка: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (screen != null) {
                    screen.stopScreen();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void gameLoop() throws IOException {
        boolean running = true;

        while (running) {
            window.render(session);

            KeyStroke key = screen.readInput();
            if (key != null) {
                switch (key.getKeyType()) {
                    case Escape:
                        showPauseMenu();
                        break;
                    case Character:
                        handleInput(Character.toLowerCase(key.getCharacter()));
                        break;
                    case ArrowUp:
                        movePlayer(0, -1);
                        break;
                    case ArrowDown:
                        movePlayer(0, 1);
                        break;
                    case ArrowLeft:
                        movePlayer(-1, 0);
                        break;
                    case ArrowRight:
                        movePlayer(1, 0);
                        break;
                }
            }

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        saveScore();
    }

    private void showPauseMenu() throws IOException {
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.ANSI.BLACK);

        int centerX = screen.getTerminalSize().getColumns() / 2;
        int centerY = screen.getTerminalSize().getRows() / 2;

        String[] options = {
                "1. Продолжить игру",
                "2. Сохранить игру",
                "3. Загрузить игру",
                "4. Полная статистика",
                "5. Главное меню",
                "6. Выход"
        };

        tg.setForegroundColor(TextColor.ANSI.WHITE_BRIGHT);
        tg.putString(centerX - 10, centerY - 5, "ПАУЗА");

        tg.setForegroundColor(TextColor.ANSI.WHITE);
        for (int i = 0; i < options.length; i++) {
            tg.putString(centerX - 10, centerY - 2 + i, options[i]);
        }

        screen.refresh();

        while (true) {
            KeyStroke key = screen.readInput();
            if (key != null && key.getKeyType() == KeyType.Character) {
                char choice = key.getCharacter();
                switch (choice) {
                    case '1':
                        return; // Продолжить игру
                    case '2':
                        saveGame();
                        showMessage("Игра сохранена!");
                        return;
                    case '3':
                        loadGame();
                        return;
                    case '4':
                        showFullStatistics();
                        return;
                    case '5':
                        restartToMainMenu();
                        return;
                    case '6':
                        saveScore();
                        System.exit(0);
                        break;
                }
            }
        }
    }

    private void showFullStatistics() throws IOException {
        // Загружаем всю статистику из всех сохранений
        List<GameSessionState> allStatistics = dataManager.loadAllStatistics();
        window.showFullStatistics(allStatistics);
    }

    private void saveGame() {
        dataManager.saveGame(session, "Player");
    }

    private void loadGame() {
        GameSession loadedSession = dataManager.loadGame();
        if (loadedSession != null) {
            session = loadedSession;
            try {
                showMessage("Игра загружена!");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                showMessage("Ошибка загрузки игры!");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void restartToMainMenu() {
        saveScore();
        try {
            start(); // Перезапускаем игру, что вернет нас в главное меню
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showMessage(String message) throws IOException {
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.ANSI.BLACK);
        tg.setForegroundColor(TextColor.ANSI.WHITE);

        int centerX = screen.getTerminalSize().getColumns() / 2;
        int centerY = screen.getTerminalSize().getRows() / 2;

        tg.putString(centerX - message.length() / 2, centerY, message);
        tg.putString(centerX - 15, centerY + 2, "Нажмите любую клавишу для продолжения");

        screen.refresh();
        screen.readInput();
    }

    private void handleInput(char input) {
        switch (input) {
            case 'w': movePlayer(0, -1); break;
            case 'a': movePlayer(-1, 0); break;
            case 's': movePlayer(0, 1); break;
            case 'd': movePlayer(1, 0); break;
            case 'h': handleWeaponSelection(); break;
            case 'j': handleFoodSelection(); break;
            case 'k': handleElixirSelection(); break;
            case 'e': handleScrollSelection(); break;
            case 'p': showHighScores(); break;
            case 't': showCurrentStatistics(); break;
            case 'q':
                saveScore();
                System.exit(0);
                break;
        }
    }

    private void handleWeaponSelection() {
        List<Item> weapons = session.getPlayer().getBackpack().getItemsByType(Item.ItemType.WEAPON);
        Item selectedItem = window.showItemSelection(session.getPlayer(), weapons, "Выберите оружие (0-9):");
        if (selectedItem != null) {
            window.handleItemSelection(session.getPlayer(), selectedItem);
        }
    }
    private void showCurrentStatistics() {
        try {
            List<GameSessionState> currentStats = new ArrayList<>();
            if (session != null && session.getSessionState() != null) {
                currentStats.add(session.getSessionState());
            }
            window.showFullStatistics(currentStats);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleFoodSelection() {
        handleConsumableSelection(Item.ItemType.FOOD, "Выберите еду:");
    }

    private void handleElixirSelection() {
        handleConsumableSelection(Item.ItemType.ELIXIR, "Выберите эликсир:");
    }

    private void handleScrollSelection() {
        handleConsumableSelection(Item.ItemType.SCROLL, "Выберите свиток:");
    }

    private void handleConsumableSelection(Item.ItemType type, String prompt) {
        List<Item> items = session.getPlayer().getBackpack().getItemsByType(type);
        Item selectedItem = window.showItemSelection(session.getPlayer(), items, prompt);
        if (selectedItem != null) {
            window.handleItemSelection(session.getPlayer(), selectedItem);
            // Обновляем статистику использования предметов
            if (session.getSessionState() != null) {
                switch (type) {
                    case FOOD:
                        session.getSessionState().incrementFoodConsumed();
                        break;
                    case ELIXIR:
                        session.getSessionState().incrementElixirsConsumed();
                        break;
                    case SCROLL:
                        session.getSessionState().incrementScrollsUsed();
                        break;
                }
                updateStatistics();
            }
        }
    }

    private void movePlayer(int dx, int dy) {
        Player player = session.getPlayer();
        int newX = player.getX() + dx;
        int newY = player.getY() + dy;

        // Проверяем, не является ли новая позиция стеной
        if (isWall(newX, newY)) {
            return;
        }

        for (Room room : session.getCurrentLevel().getRooms()) {
            if (room.isPositionValid(newX, newY)) {
                player.setX(newX);
                player.setY(newY);

                // Обновляем статистику шагов
                if (session.getSessionState() != null) {
                    session.getSessionState().incrementStepsTaken();
                    updateStatistics();
                }

                session.getFogOfWarManager().updateVisibility(newX, newY, session.getCurrentLevel());

                checkRoomContents(room, newX, newY);
                moveEnemies();
                return;
            }
        }

        // Проверка коридора
        for (Corridor corridor : session.getCurrentLevel().getCorridors()) {
            for (Position pos : corridor.getPath()) {
                if (pos.getX() == newX && pos.getY() == newY) {
                    player.setX(newX);
                    player.setY(newY);

                    // Обновляем статистику шагов
                    if (session.getSessionState() != null) {
                        session.getSessionState().incrementStepsTaken();
                        updateStatistics();
                    }

                    session.getFogOfWarManager().updateVisibility(newX, newY, session.getCurrentLevel());

                    moveEnemies();
                    return;
                }
            }
        }
    }

    private void updateStatistics() {
        if (session != null && session.getSessionState() != null) {
            GameSessionState sessionState = session.getSessionState();
            Player player = session.getPlayer();

            sessionState.setTreasuresCollected(player.getTreasuresCollected());
            sessionState.setCurrentLevelIndex(session.getCurrentLevelIndex());
            sessionState.setSessionDuration(System.currentTimeMillis() - sessionState.getSessionStartTime());
        }
    }

    private void moveEnemies() {
        for (Room room : session.getCurrentLevel().getRooms()) {
            for (Enemy enemy : new ArrayList<>(room.getEnemies())) {
                if (enemy.isAlive()) {
                    moveEnemy(enemy, room);
                }
            }
        }
    }

    private void moveEnemy(Enemy enemy, Room room) {
        Player player = session.getPlayer();

        // Если враг агрессивный и игрок в зоне обнаружения - преследуем
        if ((enemy.getHostility() == Enemy.Hostility.AGGRESSIVE || enemy.isInCombat()) &&
                enemy.getType() != Enemy.EnemyType.GHOST) {
            enemy.moveTowardsPlayer(player, room);
        } else {
            moveEnemyRandomly(enemy, room);
        }

        // Проверяем столкновение с игроком после движения
        if (enemy.getX() == player.getX() && enemy.getY() == player.getY()) {
            startBattle(enemy);
        }
    }

    private void moveEnemyRandomly(Enemy enemy, Room room) {
        int originalX = enemy.getX();
        int originalY = enemy.getY();

        int dx = 0, dy = 0;
        switch ((int) (Math.random() * 4)) {
            case 0: dx = -1; break;
            case 1: dx = 1; break;
            case 2: dy = -1; break;
            case 3: dy = 1; break;
        }

        int newX = originalX + dx;
        int newY = originalY + dy;

        if (room.isPositionValid(newX, newY) &&
                !isWall(newX, newY) &&
                !isPositionOccupiedByEnemy(newX, newY, room) &&
                !(session.getPlayer().getX() == newX && session.getPlayer().getY() == newY)) {

            enemy.setX(newX);
            enemy.setY(newY);
        }
    }

    private boolean isPositionOccupiedByEnemy(int x, int y, Room room) {
        for (Enemy enemy : room.getEnemies()) {
            if (enemy.getX() == x && enemy.getY() == y) {
                return true;
            }
        }
        return false;
    }

    private boolean isWall(int x, int y) {
        // Сначала проверяем, есть ли в этой позиции коридор
        for (Corridor corridor : session.getCurrentLevel().getCorridors()) {
            for (Position pos : corridor.getPath()) {
                if (pos.getX() == x && pos.getY() == y) {
                    return false; // Это коридор, можно ходить
                }
            }
        }

        // Если это не коридор, проверяем стены комнат
        for (Room room : session.getCurrentLevel().getRooms()) {
            // Проверяем, является ли позиция стеной комнаты
            boolean isRoomWall = (x == room.getX() || x == room.getX() + room.getWidth() - 1 ||
                    y == room.getY() || y == room.getY() + room.getHeight() - 1);

            // Проверяем, находится ли позиция внутри границ комната
            boolean isInsideRoomBounds = room.isPositionValid(x, y);

            if (isRoomWall && isInsideRoomBounds) {
                return true; // Это стена комнаты
            }
        }

        return false;
    }

    private void checkRoomContents(Room room, int x, int y) {
        // Проверка предметов
        for (Item item : room.getItems()) {
            if (item.getX() == x && item.getY() == y) {
                if (session.getPlayer().pickUpItem(item)) {
                    room.removeItem(item);
                    updateStatistics(); // Обновляем статистику сокровищ
                }
                break;
            }
        }

        // Проверка врагов
        for (Enemy enemy : room.getEnemies()) {
            if (enemy.getX() == x && enemy.getY() == y) {
                startBattle(enemy);
                break;
            }
        }

        // Проверка выхода
        if (room.hasExit() && room.getExitPosition().getX() == x && room.getExitPosition().getY() == y) {
            session.moveToNextLevel();
            // Обновляем статистику уровня
            updateStatistics();
            // Автосохранение при переходе на новый уровень
            saveGame();
        }
    }

    private void startBattle(Enemy enemy) {
        Battle battle = new Battle(session.getPlayer(), enemy, session.getSessionState());

        if (battle.isPlayerVictory()) {
            // Удаляем мертвого врага из комнаты
            for (Room room : session.getCurrentLevel().getRooms()) {
                if (room.getEnemies().contains(enemy)) {
                    room.removeEnemy(enemy);
                    break;
                }
            }
            // Обновляем статистику
            updateStatistics();
            // Показываем сообщение о победе
            showBattleResult("Победа! Вы победили " + enemy.getName());
        } else if (battle.isEnemyVictory()) {
            // Игрок умер
            showBattleResult("Поражение! " + enemy.getName() + " убил вас");
            gameOver();
        }
    }

    private void showBattleResult(String message) {
        try {
            TerminalSize size = screen.getTerminalSize();
            TextGraphics tg = screen.newTextGraphics();

            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.setBackgroundColor(TextColor.ANSI.BLACK);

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

    private void gameOver() {
        // Сохраняем финальную статистику
        updateStatistics();
        saveScore();
        try {
            showBattleResult("Игра окончена! Ваш счет: " + session.getPlayer().getTreasuresCollected());
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.exit(0);
    }

    private void showHighScores() {
        window.showHighScores(scoreManager.getHighScores());
    }

    private void saveScore() {
        Player player = session.getPlayer();
        ScoreRecord record = new ScoreRecord(
                "Player",
                session.getCurrentLevelIndex(),
                player.getTreasuresCollected()
        );
        scoreManager.addScore(record);
        // Также сохраняем в общий файл рекордов
        dataManager.saveAllScores(scoreManager.getHighScores());
    }

    public static void main(String[] args) {
        new Game().start();
    }
}