package calculator;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.util.Duration;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import java.util.ArrayList;
import java.util.List;

public class CalculatorController {

    @FXML
    private TextField display;

    private final ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");

    // -------------------------------
    // Number button pressed
    // -------------------------------
    @FXML
    private void numberPressed(ActionEvent event) {
        Button btn = (Button) event.getSource();
        display.appendText(btn.getText());
        animateButton(btn);
    }

    // -------------------------------
    // Operator button pressed
    // -------------------------------
    @FXML
    private void operatorPressed(ActionEvent event) {
        Button btn = (Button) event.getSource();
        display.appendText(btn.getText());
        animateButton(btn);
    }

    // -------------------------------
    // Clear display
    // -------------------------------
    @FXML
    private void clearDisplay(ActionEvent event) {
        display.clear();
        animateButton((Button) event.getSource());
    }

    // -------------------------------
    // Calculate expression
    // -------------------------------
    @FXML
    private void calculate(ActionEvent event) {
        Button btn = (Button) event.getSource();
        animateButton(btn);

        try {
            String expr = display.getText();

            // Replace scientific functions with JavaScript equivalents
            expr = expr.replaceAll("(?i)sin", "Math.sin")
                    .replaceAll("(?i)cos", "Math.cos")
                    .replaceAll("(?i)tan", "Math.tan")
                    .replaceAll("(?i)log", "Math.log10")
                    .replaceAll("(?i)ln", "Math.log")
                    .replaceAll("(?i)exp", "Math.exp");

            // Handle ^ operator manually (since Nashorn doesn’t support **)
            if (expr.contains("^")) {
                expr = handlePowerOperator(expr);
            }

            Object result = engine.eval(expr);
            display.setText(String.valueOf(result));
        } catch (ScriptException e) {
            display.setText("Error");
        } catch (Exception e) {
            display.setText("Error");
        }
    }

    /**
     * Converts all ^ operators in an expression into nested Math.pow() calls.
     * Supports multiple powers: 2^3^2 → Math.pow(2, Math.pow(3, 2))
     */
    private String handlePowerOperator(String expr) {
        // A simple approach: split by ^ and rebuild right-associative Math.pow chains.
        // NOTE: This assumes operands are simple expressions (numbers or Math.* calls).
        String[] parts = expr.split("\\^");
        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
        }

        String result = parts[parts.length - 1];
        for (int i = parts.length - 2; i >= 0; i--) {
            result = "Math.pow(" + parts[i] + "," + result + ")";
        }
        return result;
    }

    // -------------------------------
    // Button animation (scale effect)
    // -------------------------------
    private void animateButton(Button btn) {
        ScaleTransition st = new ScaleTransition(Duration.millis(120), btn);
        st.setFromX(1.0);
        st.setFromY(1.0);
        st.setToX(1.15);
        st.setToY(1.15);
        st.setAutoReverse(true);
        st.setCycleCount(2);
        st.play();
    }

    // -------------------------------
    // Fade transition helper that preserves the current stylesheets
    // -------------------------------
    private void fadeSwitch(Parent newRoot) {
        Scene scene = display.getScene();
        if (scene == null) return;

        // Preserve current stylesheets
        List<String> sheets = new ArrayList<>(scene.getStylesheets());

        // Fade out old root (optional) then set new root and fade in:
        scene.setRoot(newRoot);
        scene.getStylesheets().setAll(sheets);

        FadeTransition ft = new FadeTransition(Duration.millis(400), newRoot);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();
    }

    // -------------------------------
    // Switch to Calculator view
    // -------------------------------
    @FXML
    private void showCalculator() throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("UI/calculator.fxml"));
        fadeSwitch(root);
    }

    // -------------------------------
    // Switch to Unit Converter view
    // -------------------------------
    @FXML
    private void showUnitConverter() throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("UI/unit_converter.fxml"));
        fadeSwitch(root);
    }

    // -------------------------------
    // Theme switching (manual)
    // -------------------------------
    @FXML
    private void setDarkTheme() {
        Scene scene = display.getScene();
        if (scene == null) return;
        scene.getStylesheets().clear();
        scene.getStylesheets().add(getClass().getResource("styles/styles.css").toExternalForm());
    }

    @FXML
    private void setLightTheme() {
        Scene scene = display.getScene();
        if (scene == null) return;
        scene.getStylesheets().clear();
        scene.getStylesheets().add(getClass().getResource("styles/light.css").toExternalForm());
    }
}
