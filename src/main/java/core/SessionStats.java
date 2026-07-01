package core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class SessionStats {
    private long startTime = 0;
    private int totalKeystrokes = 0;
    private int correctKeystrokes = 0;
    private int errors = 0;
    private boolean isStarted = false;
    private boolean isFinished = false;

    public void start() {
        if (!isStarted) {
            startTime = System.currentTimeMillis();
            isStarted = true;
        }
    }

    public void stop() {
        isFinished = true;
    }

    public void registerCorrect() {
        if (!isFinished) correctKeystrokes++;
        totalKeystrokes++;
    }

    public void registerError() {
        if (!isFinished) errors++;
        totalKeystrokes++;
    }

    public int getWpm() {
        if (!isStarted || totalKeystrokes == 0) return 0;
        long elapsedMs = System.currentTimeMillis() - startTime;
        if (elapsedMs == 0) return 0;
        double minutes = elapsedMs / 60000.0;
        double words = (correctKeystrokes) / 5.0;
        return (int) (words / minutes);
    }

    public int getAccuracy() {
        if (totalKeystrokes == 0) return 100;
        return (int) (((double) correctKeystrokes / totalKeystrokes) * 100);
    }

    public boolean isFinished() { return isFinished; }

    public void saveStats() {
        try {
            File dir = new File("stats");
            if (!dir.exists()) dir.mkdir();
            File file = new File(dir, "typing_stats_" + System.currentTimeMillis() + ".json");
            try (FileWriter writer = new FileWriter(file)) {
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                gson.toJson(this, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}