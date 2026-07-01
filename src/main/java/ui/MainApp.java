package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    private static Scene mainScene;
    private static boolean isDarkMode = true;

    @Override
    public void start(Stage primaryStage) {
        TypingController controller = new TypingController();
        mainScene = new Scene(controller.getView(), 900, 700);

        applyTheme();

        mainScene.setOnKeyTyped(e -> controller.handleKeyTyped(e.getCharacter().charAt(0)));
        mainScene.setOnKeyPressed(e -> controller.handleKeyPressed(e.getCode()));
        mainScene.setOnKeyReleased(e -> controller.handleKeyReleased(e.getCode()));

        primaryStage.setTitle("JavaFX Typing Tutor");
        primaryStage.setScene(mainScene);
        primaryStage.show();
    }

    public static void toggleTheme() {
        isDarkMode = !isDarkMode;
        applyTheme();
    }

    private static void applyTheme() {
        mainScene.getStylesheets().clear();
        String cssFile = isDarkMode ? "/css/dark.css" : "/css/light.css";
        mainScene.getStylesheets().add(MainApp.class.getResource(cssFile).toExternalForm());
    }

    public static void main(String[] args) {
        launch(args);
    }
}