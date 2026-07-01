package ui;

import core.LessonLoader;
import core.TypingEngine;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.util.List;
import java.util.Random;

public class TypingController {
    private VBox root;
    private TypingEngine engine;
    private TextFlow textFlow;
    private Label statsLabel;
    private KeyboardView keyboardView;
    private ComboBox<LessonLoader.Lesson> lessonComboBox;

    public TypingController() {
        engine = new TypingEngine();
        initUI();
        loadFreestyle();
    }

    private void initUI() {
        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.getStyleClass().add("background");

        HBox topBar = new HBox(10);
        Button btnFreestyle = new Button("Freestyle");
        btnFreestyle.setOnAction(e -> loadFreestyle());

        Button btnCustom = new Button("Custom Text");
        btnCustom.setOnAction(e -> loadCustom());

        lessonComboBox = new ComboBox<>();
        List<LessonLoader.Lesson> lessons = LessonLoader.loadLessons();
        lessonComboBox.getItems().addAll(lessons);
        lessonComboBox.setPromptText("Java Lessons");
        lessonComboBox.setOnAction(e -> loadLesson(lessonComboBox.getValue()));

        Button btnToggleTheme = new Button("Toggle Theme");
        btnToggleTheme.setOnAction(e -> MainApp.toggleTheme());

        statsLabel = new Label("WPM: 0 | Accuracy: 100%");
        statsLabel.getStyleClass().add("stats-label");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        topBar.getChildren().addAll(btnFreestyle, btnCustom, lessonComboBox, spacer, statsLabel, btnToggleTheme);

        textFlow = new TextFlow();
        textFlow.getStyleClass().add("text-flow");

        ScrollPane scrollPane = new ScrollPane(textFlow);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(300);

        keyboardView = new KeyboardView();

        root.getChildren().addAll(topBar, scrollPane, keyboardView.getView());

        Thread updateThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(500);
                    Platform.runLater(this::updateStats);
                } catch (InterruptedException ex) { break; }
            }
        });
        updateThread.setDaemon(true);
        updateThread.start();
    }

    public VBox getView() { return root; }

    private void loadFreestyle() {
        String[] words = {"public", "class", "void", "main", "String", "int", "boolean", "if", "else", "for", "while", "return", "new", "import"};
        StringBuilder sb = new StringBuilder();
        Random r = new Random();
        for (int i = 0; i < 30; i++) {
            sb.append(words[r.nextInt(words.length)]).append(" ");
        }
        engine.loadText(sb.toString().trim());
        renderText();
    }

    private void loadCustom() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Custom Text");
        dialog.setHeaderText("Paste your text:");
        dialog.showAndWait().ifPresent(text -> {
            engine.loadText(text);
            renderText();
        });
    }

    private void loadLesson(LessonLoader.Lesson lesson) {
        if (lesson == null) return;
        engine.loadText(lesson.code);
        renderText();
    }

    public void handleKeyTyped(char c) {
        if (c == '\r') c = '\n';
        if (c == 27) return; 
        engine.processType(c);
        renderText();
    }

    public void handleKeyPressed(KeyCode code) {
        if (code == KeyCode.BACK_SPACE) {
            engine.processBackspace();
            renderText();
        }
        keyboardView.highlightKey(code.getName().toUpperCase(), true);
    }

    public void handleKeyReleased(KeyCode code) {
        keyboardView.highlightKey(code.getName().toUpperCase(), false);
    }

    private void renderText() {
        textFlow.getChildren().clear();
        String target = engine.getTargetText();
        int current = engine.getCurrentIndex();
        boolean error = engine.isHasError();

        for (int i = 0; i < target.length(); i++) {
            char c = target.charAt(i);
            Text t = new Text(c == '\n' ? "\u21B5\n" : String.valueOf(c));

            if (i < current) {
                t.getStyleClass().add("text-correct");
            } else if (i == current) {
                if (error) {
                    t.getStyleClass().add("text-error");
                } else {
                    t.getStyleClass().add("text-current");
                }
            } else {
                t.getStyleClass().add("text-pending");
            }
            textFlow.getChildren().add(t);
        }
    }

    private void updateStats() {
        statsLabel.setText(String.format("WPM: %d | Accuracy: %d%%", 
            engine.getStats().getWpm(), engine.getStats().getAccuracy()));
    }
}