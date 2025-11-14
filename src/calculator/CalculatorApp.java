package calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.animation.FadeTransition;
import javafx.util.Duration;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ui/calculator.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 450, 550);

        // Default to dark stylesheet
        scene.getStylesheets().add(getClass().getResource("styles/styles.css").toExternalForm());

        // Fade-in animation
        FadeTransition ft = new FadeTransition(Duration.millis(800), root);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();

        stage.setTitle("Scientific Calculator & Unit Converter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
