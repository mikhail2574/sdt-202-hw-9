package com.example.sdt202hw9;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import com.example.sdt202hw9.BinarySearchST;

import java.util.ArrayList;
import java.util.List;

public class PutVisualizationApp extends Application {

    private final BinarySearchST<String, String> table = new BinarySearchST<>();
    private final VBox stepsBox = new VBox(8);
    private final HBox cellsRow = new HBox(8);
    private final Label statusLabel = new Label("Insert a key/value pair and press Visualize PUT.");

    @Override
    public void start(Stage stage) {
        TextField keyField = new TextField();
        keyField.setPromptText("Key");

        TextField valueField = new TextField();
        valueField.setPromptText("Value");

        Button visualizeButton = new Button("Visualize PUT");
        visualizeButton.setOnAction(event -> visualizePut(keyField.getText(), valueField.getText()));

        HBox inputRow = new HBox(10, keyField, valueField, visualizeButton);
        inputRow.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(keyField, Priority.ALWAYS);
        HBox.setHgrow(valueField, Priority.ALWAYS);

        statusLabel.setWrapText(true);
        statusLabel.setFont(Font.font(14));

        stepsBox.setPadding(new Insets(10));

        VBox center = new VBox(14,
                new Label("Current ordered array:"),
                cellsRow,
                new Label("PUT operation steps:"),
                stepsBox
        );
        center.setPadding(new Insets(16));

        BorderPane root = new BorderPane();
        root.setTop(new VBox(10, inputRow, statusLabel));
        root.setCenter(center);
        BorderPane.setMargin(root.getTop(), new Insets(16, 16, 0, 16));

        redrawCells(-1, null, null);

        Scene scene = new Scene(root, 820, 520);
        stage.setTitle("Ordered Symbol Table - PUT Visualization");
        stage.setScene(scene);
        stage.show();
    }

    private void visualizePut(String rawKey, String rawValue) {
        stepsBox.getChildren().clear();

        String key = rawKey == null ? "" : rawKey.trim();
        String value = rawValue == null ? "" : rawValue.trim();

        if (key.isEmpty() || value.isEmpty()) {
            statusLabel.setText("Both key and value must be entered.");
            redrawCells(-1, null, null);
            return;
        }

        List<Label> stepLabels = new ArrayList<>();
        int insertionIndex = table.rank(key);

        addStep(stepLabels, "1. Current table: " + table.debugTable());
        addStep(stepLabels, "2. rank(" + key + ") = " + insertionIndex + ". This is the insertion/update position.");

        if (!table.isEmpty() && insertionIndex < table.size() && table.keyAt(insertionIndex).compareTo(key) == 0) {
            addStep(stepLabels, "3. Key already exists. Replace its value.");
            table.put(key, value);
            addStep(stepLabels, "4. Result: " + table.debugTable());
            statusLabel.setText("Updated existing key: " + key);
            redrawCells(insertionIndex, key, value);
        } else {
            addStep(stepLabels, "3. Key does not exist. Elements from index " + insertionIndex + " shift one position to the right.");
            table.put(key, value);
            addStep(stepLabels, "4. Insert new pair at index " + insertionIndex + ".");
            addStep(stepLabels, "5. Result: " + table.debugTable());
            statusLabel.setText("Inserted new key: " + key);
            redrawCells(insertionIndex, key, value);
        }

        stepsBox.getChildren().addAll(stepLabels);
    }

    private void addStep(List<Label> labels, String text) {
        Label label = new Label(text);
        label.setWrapText(true);
        labels.add(label);
    }

    private void redrawCells(int highlightIndex, String insertedKey, String insertedValue) {
        cellsRow.getChildren().clear();

        if (table.isEmpty()) {
            Label empty = createCell("empty");
            empty.setStyle(baseCellStyle() + "-fx-background-color: #f4f4f4;");
            cellsRow.getChildren().add(empty);
            return;
        }

        for (int i = 0; i < table.size(); i++) {
            String text = i + ": " + table.keyAt(i) + " = " + table.valueAt(i);
            Label cell = createCell(text);

            if (i == highlightIndex && table.keyAt(i).equals(insertedKey) && table.valueAt(i).equals(insertedValue)) {
                cell.setStyle(baseCellStyle() + "-fx-background-color: #d9f7be; -fx-border-color: #52c41a;");
            } else {
                cell.setStyle(baseCellStyle() + "-fx-background-color: #ffffff;");
            }

            cellsRow.getChildren().add(cell);
        }
    }

    private Label createCell(String text) {
        Label label = new Label(text);
        label.setMinWidth(120);
        label.setPadding(new Insets(12));
        return label;
    }

    private String baseCellStyle() {
        return "-fx-border-color: #999999; -fx-border-radius: 6; -fx-background-radius: 6;";
    }

    public static void main(String[] args) {
        launch(args);
    }
}
