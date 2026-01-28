package domain;

import domain.entity.ScoreRecord;
import domain.datalayer.GameDataManager;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighScoreManager {
    private static final String SCORES_FILE = "highscores.dat";
    private List<ScoreRecord> highScores;
    private GameDataManager dataManager;

    public HighScoreManager() {
        this.dataManager = new GameDataManager();
        this.highScores = new ArrayList<>();
        loadScores();
    }

    public void addScore(ScoreRecord record) {
        highScores.add(record);
        Collections.sort(highScores, (r1, r2) -> r2.getTreasures() - r1.getTreasures());
        if (highScores.size() > 10) {
            highScores = new ArrayList<>(highScores.subList(0, 10));
        }
        saveScores();
    }

    public List<ScoreRecord> getHighScores() {
        return new ArrayList<>(highScores);
    }

    private void loadScores() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SCORES_FILE))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                highScores = new ArrayList<>((List<ScoreRecord>) obj);
            }
        } catch (FileNotFoundException e) {
            // Файл не найден - нормально при первом запуске
            System.out.println("Файл рекордов не найден, создаем новый");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка при загрузке рекордов: " + e.getMessage());
            // Пробуем загрузить из JSON как запасной вариант
            loadScoresFromJson();
        }
    }

    private void loadScoresFromJson() {
        try {
            List<ScoreRecord> scores = dataManager.loadAllScores();
            if (scores != null) {
                highScores = scores;
            }
        } catch (Exception e) {
            System.err.println("Ошибка при загрузке рекордов из JSON: " + e.getMessage());
        }
    }

    private void saveScores() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SCORES_FILE))) {
            oos.writeObject(new ArrayList<>(highScores));
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении рекордов: " + e.getMessage());
            // Пробуем сохранить в JSON как запасной вариант
            saveScoresToJson();
        }
    }

    private void saveScoresToJson() {
        try {
            dataManager.saveAllScores(highScores);
        } catch (Exception e) {
            System.err.println("Ошибка при сохранении рекордов в JSON: " + e.getMessage());
        }
    }
}