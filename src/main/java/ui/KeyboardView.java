package ui;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import java.util.HashMap;
import java.util.Map;

public class KeyboardView {
    private VBox view;
    private Map<String, Rectangle> keyMap = new HashMap<>();

    private final String[][] layout = {
        {"`", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "-", "=", "BACKSPACE"},
        {"TAB", "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P", "[", "]", "\\"},
        {"CAPS", "A", "S", "D", "F", "G", "H", "J", "K", "L", ";", "'", "ENTER"},
        {"SHIFT", "Z", "X", "C", "V", "B", "N", "M", ",", ".", "/", "SHIFT"},
        {"SPACE"}
    };

    public KeyboardView() {
        view = new VBox(5);
        view.setAlignment(Pos.CENTER);
        buildKeyboard();
    }

    public VBox getView() { return view; }

    private void buildKeyboard() {
        for (String[] row : layout) {
            HBox rowBox = new HBox(5);
            rowBox.setAlignment(Pos.CENTER);
            for (String key : row) {
                StackPane keyPane = new StackPane();
                double width = 40;
                if (key.equals("SPACE")) width = 300;
                else if (key.length() > 1) width = 80;

                Rectangle bg = new Rectangle(width, 40);
                bg.getStyleClass().add("key-bg");
                bg.setArcWidth(10);
                bg.setArcHeight(10);

                Text text = new Text(key);
                text.getStyleClass().add("key-text");

                keyPane.getChildren().addAll(bg, text);
                rowBox.getChildren().add(keyPane);

                keyMap.put(key, bg);
            }
            view.getChildren().add(rowBox);
        }
    }

    public void highlightKey(String keyName, boolean isPressed) {
        String lookup = keyName;
        if (keyName.equals("SPACE")) lookup = "SPACE";
        else if (keyName.equals("ENTER")) lookup = "ENTER";

        Rectangle bg = keyMap.get(lookup);
        if (bg != null) {
            if (isPressed) {
                bg.getStyleClass().add("key-pressed");
            } else {
                bg.getStyleClass().remove("key-pressed");
            }
        }
    }
}