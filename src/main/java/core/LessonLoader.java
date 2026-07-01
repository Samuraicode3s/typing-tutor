package core;

import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class LessonLoader {
    public static class Lesson {
        public String title;
        public String description;
        public String code;
        public String explanation;
        @Override
        public String toString() { return title; }
    }

    public static List<Lesson> loadLessons() {
        List<Lesson> lessons = new ArrayList<>();
        Gson gson = new Gson();
        for (int i = 1; i <= 10; i++) {
            String fileName = String.format("/lessons/lesson%02d.json", i);
            try (Reader reader = new InputStreamReader(LessonLoader.class.getResourceAsStream(fileName), StandardCharsets.UTF_8)) {
                Lesson l = gson.fromJson(reader, Lesson.class);
                if (l != null) lessons.add(l);
            } catch (Exception e) {
                System.err.println("Could not load " + fileName);
            }
        }
        return lessons;
    }
}