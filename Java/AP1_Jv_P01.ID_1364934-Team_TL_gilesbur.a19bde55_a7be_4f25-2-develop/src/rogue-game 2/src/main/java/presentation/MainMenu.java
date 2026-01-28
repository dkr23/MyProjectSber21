package presentation;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import domain.datalayer.GameDataManager;
import domain.datalayer.GameSessionState;
import domain.entity.GameSession;
import domain.HighScoreManager;
import domain.entity.Player;
import domain.entity.ScoreRecord;

import java.io.IOException;
import java.util.List;

public class MainMenu {
    private final Screen screen;
    private final TextGraphics textGraphics;
    private final GameDataManager dataManager;
    private final HighScoreManager scoreManager;

    public MainMenu(Screen screen) {
        this.screen = screen;
        this.textGraphics = screen.newTextGraphics();
        this.dataManager = new GameDataManager();
        this.scoreManager = new HighScoreManager();
    }

    public GameSession show() throws IOException {
        while (true) {
            screen.clear();
            textGraphics.setBackgroundColor(TextColor.ANSI.BLACK);

            int centerX = screen.getTerminalSize().getColumns() / 2;
            int centerY = screen.getTerminalSize().getRows() / 2;

            // Заголовок
            String title = "ROGUE GAME";
            textGraphics.setForegroundColor(TextColor.ANSI.WHITE_BRIGHT);
            textGraphics.putString(centerX - title.length() / 2, centerY - 5, title);

            // Опции меню
            String[] options = {
                    "1. Новая игра",
                    "2. Загрузить игру",
                    "3. Таблица рекордов",
                    "4. Полная статистика",
                    "5. Выход"
            };

            textGraphics.setForegroundColor(TextColor.ANSI.WHITE);
            for (int i = 0; i < options.length; i++) {
                textGraphics.putString(centerX - 10, centerY - 2 + i * 2, options[i]);
            }

            // Показываем информацию о наличии сохранения
            if (dataManager.hasSaveFile()) {
                textGraphics.setForegroundColor(TextColor.ANSI.GREEN);
                textGraphics.putString(centerX - 15, centerY + 6, "✓ Сохранение обнаружено");
            }

            screen.refresh();

            KeyStroke key = screen.readInput();
            if (key != null) {
                switch (key.getKeyType()) {
                    case Character:
                        char choice = key.getCharacter();
                        switch (choice) {
                            case '1':
                                return startNewGame();
                            case '2':
                                if (dataManager.hasSaveFile()) {
                                    return loadGame();
                                } else {
                                    showMessage("Сохранений не найдено!");
                                }
                                break;
                            case '3':
                                showHighScores();
                                break;
                            case '4':
                                showFullStatistics();
                                break;
                            case '5':
                                System.exit(0);
                                break;
                        }
                        break;
                    case Escape:
                        System.exit(0);
                        break;
                }
            }
        }
    }

    private void showFullStatistics() throws IOException {
        GameDataManager dataManager = new GameDataManager();
        List<GameSessionState> statistics = dataManager.loadAllStatistics();

        GameWindow gameWindow = new GameWindow(screen);
        gameWindow.showFullStatistics(statistics);
    }
    private GameSession startNewGame() {
        Player player = new Player(100, 100, 10, 10, null);
        return new GameSession(player);
    }

    private GameSession loadGame() {
        try {
            SaveSelectionMenu saveMenu = new SaveSelectionMenu(screen);
            GameSession session = saveMenu.showSaveSelection();
            if (session != null) {
                showMessage("Игра загружена успешно!");
                return session;
            }
        } catch (Exception e) {
            showMessage("Ошибка загрузки: " + e.getMessage());
        }
        return null;
    }

    private void showHighScores() throws IOException {
        // Используем правильный метод получения рекордов
        List<ScoreRecord> scores = scoreManager.getHighScores();

        screen.clear();
        textGraphics.setBackgroundColor(TextColor.ANSI.BLACK);

        int screenWidth = screen.getTerminalSize().getColumns();
        int screenHeight = screen.getTerminalSize().getRows();

        // Заголовок
        String title = "ТАБЛИЦА РЕКОРДОВ";
        int centerX = (screenWidth - title.length()) / 2;
        textGraphics.setForegroundColor(TextColor.ANSI.WHITE_BRIGHT);
        textGraphics.putString(centerX, 2, title);

        // Заголовки колонок
        String headers = "МЕСТО  ИГРОК     УРОВЕНЬ  СОКРОВИЩА";
        int headersX = (screenWidth - headers.length()) / 2;
        textGraphics.setForegroundColor(TextColor.ANSI.YELLOW);
        textGraphics.putString(headersX, 4, headers);

        // Список рекордов
        textGraphics.setForegroundColor(TextColor.ANSI.WHITE);
        if (scores.isEmpty()) {
            String noScores = "Рекордов пока нет!";
            int noScoresX = (screenWidth - noScores.length()) / 2;
            textGraphics.putString(noScoresX, 6, noScores);
        } else {
            for (int i = 0; i < scores.size() && i < 10; i++) {
                ScoreRecord record = scores.get(i);
                String scoreLine = String.format("%2d. %-10s %3d      %6d",
                        i + 1,
                        record.getPlayerName().length() > 10 ?
                                record.getPlayerName().substring(0, 10) : record.getPlayerName(),
                        record.getLevel(),
                        record.getTreasures());

                int lineX = (screenWidth - scoreLine.length()) / 2;
                textGraphics.putString(lineX, 6 + i, scoreLine);
            }
        }

        // Инструкция для возврата
        String instruction = "Нажмите любую клавишу для возврата";
        int instX = (screenWidth - instruction.length()) / 2;
        textGraphics.putString(instX, screenHeight - 2, instruction);

        screen.refresh();
        screen.readInput();
    }

    private void showMessage(String message) {
        try {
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}