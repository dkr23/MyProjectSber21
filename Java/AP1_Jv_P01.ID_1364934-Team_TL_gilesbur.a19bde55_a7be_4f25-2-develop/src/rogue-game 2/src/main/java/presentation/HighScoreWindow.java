package presentation;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import domain.HighScoreManager;
import domain.entity.ScoreRecord;

import java.io.IOException;
import java.util.List;

public class HighScoreWindow {
    private final Screen screen;
    private final TextGraphics textGraphics;

    private static final TextColor TITLE_COLOR = TextColor.ANSI.WHITE_BRIGHT;
    private static final TextColor HEADER_COLOR = TextColor.ANSI.YELLOW;
    private static final TextColor ITEM_COLOR = TextColor.ANSI.WHITE;
    private static final TextColor BG_COLOR = TextColor.ANSI.BLACK;

    public HighScoreWindow(Screen screen) {
        this.screen = screen;
        this.textGraphics = screen.newTextGraphics();
    }

    public void showHighScores(HighScoreManager scoreManager) throws IOException {
        List<ScoreRecord> scores = scoreManager.getHighScores();

        screen.clear();
        textGraphics.setBackgroundColor(BG_COLOR);

        int screenWidth = screen.getTerminalSize().getColumns();
        int screenHeight = screen.getTerminalSize().getRows();

        // Заголовок
        String title = "ТАБЛИЦА РЕКОРДОВ";
        int centerX = (screenWidth - title.length()) / 2;
        textGraphics.setForegroundColor(TITLE_COLOR);
        textGraphics.putString(centerX, 2, title);

        // Заголовки колонок
        String headers = "МЕСТО  УРОВЕНЬ  СОКРОВИЩА";
        int headersX = (screenWidth - headers.length()) / 2;
        textGraphics.setForegroundColor(HEADER_COLOR);
        textGraphics.putString(headersX, 4, headers);

        // Список рекордов
        textGraphics.setForegroundColor(ITEM_COLOR);
        if (scores.isEmpty()) {
            String noScores = "Рекордов пока нет!";
            int noScoresX = (screenWidth - noScores.length()) / 2;
            textGraphics.putString(noScoresX, 6, noScores);
        } else {
            for (int i = 0; i < scores.size(); i++) {
                ScoreRecord record = scores.get(i);
                String scoreLine = String.format("%2d.     %3d      %6d",
                        i + 1, record.getLevel(), record.getTreasures());

                int lineX = (screenWidth - scoreLine.length()) / 2;
                textGraphics.putString(lineX, 6 + i, scoreLine);
            }
        }

        // Инструкция для возврата
        String instruction = "Нажмите любую клавишу для возврата";
        int instX = (screenWidth - instruction.length()) / 2;
        textGraphics.putString(instX, screenHeight - 2, instruction);

        screen.refresh();

        // Ждем нажатия любой клавиши
        screen.readInput();
    }
}