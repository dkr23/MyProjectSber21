package presentation;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import domain.datalayer.GameDataManager;
import domain.entity.GameSession;

import java.io.IOException;
import java.util.List;

public class SaveSelectionMenu {
    private final Screen screen;
    private final TextGraphics textGraphics;
    private final GameDataManager dataManager;

    public SaveSelectionMenu(Screen screen) {
        this.screen = screen;
        this.textGraphics = screen.newTextGraphics();
        this.dataManager = new GameDataManager();
    }

    public GameSession showSaveSelection() throws IOException {
        List<GameDataManager.SaveFileInfo> saveInfos = dataManager.getSaveFilesInfo();

        if (saveInfos.isEmpty()) {
            showMessage("Сохранений не найдено!");
            return null;
        }

        while (true) {
            screen.clear();
            textGraphics.setBackgroundColor(TextColor.ANSI.BLACK);

            int centerX = screen.getTerminalSize().getColumns() / 2;
            int centerY = screen.getTerminalSize().getRows() / 2;

            // Заголовок
            String title = "ВЫБЕРИТЕ СОХРАНЕНИЕ";
            textGraphics.setForegroundColor(TextColor.ANSI.WHITE_BRIGHT);
            textGraphics.putString(centerX - title.length() / 2, 2, title);

            // Заголовки колонок
            String headers = "№  ИГРОК     УРОВЕНЬ  СОКРОВИЩА  ДАТА";
            textGraphics.setForegroundColor(TextColor.ANSI.YELLOW);
            textGraphics.putString(5, 4, headers);

            // Список сохранений
            textGraphics.setForegroundColor(TextColor.ANSI.WHITE);
            for (int i = 0; i < saveInfos.size() && i < 8; i++) {
                GameDataManager.SaveFileInfo save = saveInfos.get(i);
                String saveInfo = String.format("%d. %-8s %5d %8d %s",
                        i + 1,
                        save.getPlayerName(),
                        save.getLevel(),
                        save.getTreasures(),
                        save.getFormattedTime());

                textGraphics.putString(5, 6 + i, saveInfo);
            }

            // Инструкция
            textGraphics.setForegroundColor(TextColor.ANSI.CYAN);
            textGraphics.putString(5, 16, "Выберите номер сохранения (1-" + Math.min(saveInfos.size(), 8) + ")");
            textGraphics.putString(5, 17, "ESC - возврат в меню");

            screen.refresh();

            KeyStroke key = screen.readInput();
            if (key != null) {
                if (key.getKeyType() == com.googlecode.lanterna.input.KeyType.Escape) {
                    return null;
                } else if (key.getKeyType() == com.googlecode.lanterna.input.KeyType.Character) {
                    char choice = key.getCharacter();
                    int index = Character.getNumericValue(choice) - 1;
                    if (index >= 0 && index < saveInfos.size() && index < 8) {
                        GameDataManager.SaveFileInfo selectedSave = saveInfos.get(index);
                        GameSession session = dataManager.loadSpecificSave(selectedSave.getFileName());
                        if (session != null) {
                            showMessage("Игра загружена! Уровень: " + selectedSave.getLevel() +
                                    ", Сокровища: " + selectedSave.getTreasures());
                            return session;
                        } else {
                            showMessage("Ошибка загрузки сохранения!");
                        }
                    }
                }
            }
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
}