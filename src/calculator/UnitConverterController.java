package calculator;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.util.ArrayList;
import java.util.List;

public class UnitConverterController {

    @FXML
    private TextField inputField;
    @FXML
    private ComboBox<String> fromUnit;
    @FXML
    private ComboBox<String> toUnit;
    @FXML
    private TextField resultField;

    @FXML
    public void initialize() {
        // Length units
        fromUnit.getItems().addAll("Meter", "Inch", "Foot", "Kilometer", "Mile");
        toUnit.getItems().addAll("Meter", "Inch", "Foot", "Kilometer", "Mile");
        fromUnit.getSelectionModel().selectFirst();
        toUnit.getSelectionModel().select(1);
    }

    @FXML
    private void convert() {
        String from = fromUnit.getValue();
        String to = toUnit.getValue();
        String inputText = inputField.getText();

        if (inputText == null || inputText.isEmpty()) {
            resultField.setText("Enter a value");
            return;
        }

        try {
            double value = Double.parseDouble(inputText);
            double result = convertLength(value, from, to);
            resultField.setText(String.format("%.4f", result));
        } catch (NumberFormatException e) {
            resultField.setText("Invalid number");
        }
    }

    private double convertLength(double value, String from, String to) {
        double meters = 0;

        // Convert from source unit to meters
        if (from.equals("Meter")) meters = value;
        else if (from.equals("Inch")) meters = value * 0.0254;
        else if (from.equals("Foot")) meters = value * 0.3048;
        else if (from.equals("Kilometer")) meters = value * 1000;
        else if (from.equals("Mile")) meters = value * 1609.34;

        // Convert from meters to target unit
        if (to.equals("Meter")) return meters;
        else if (to.equals("Inch")) return meters / 0.0254;
        else if (to.equals("Foot")) return meters / 0.3048;
        else if (to.equals("Kilometer")) return meters / 1000;
        else if (to.equals("Mile")) return meters / 1609.34;
        else return meters;
    }

    @FXML
    private void copyToClipboard() {
        Clipboard clipboard = Clipboard.getSystemClipboard();
        ClipboardContent content = new ClipboardContent();
        content.putString(resultField.getText());
        clipboard.setContent(content);
    }

    @FXML
    private void showCalculator() throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("UI/calculator.fxml"));

        Scene scene = inputField.getScene();
        if (scene == null) return;

        // Preserve current stylesheets
        List<String> sheets = new ArrayList<>(scene.getStylesheets());

        scene.setRoot(root);
        scene.getStylesheets().setAll(sheets);

        // Fade-in is optional (handled in controller if desired)
    }

    @FXML
    private void showUnitConverter() {
        // already in this view
    }

    // === Theme Switch Methods ===
    @FXML
    private void setDarkTheme() {
        Scene scene = inputField.getScene();
        if (scene == null) return;
        scene.getStylesheets().clear();
        scene.getStylesheets().add(getClass().getResource("styles/styles.css").toExternalForm());
    }

    @FXML
    private void setLightTheme() {
        Scene scene = inputField.getScene();
        if (scene == null) return;
        scene.getStylesheets().clear();
        scene.getStylesheets().add(getClass().getResource("styles/light.css").toExternalForm());
    }
}
