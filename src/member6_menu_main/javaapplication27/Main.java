/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication27;

/**
 *
 * @author User
 */
import com.racing.model.Track;
import com.racing.ui.RaceConfig;
import com.racing.ui.RaceView;
import com.racing.ui.SelectionView;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.control.Label;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main extends Application {
    private Scene scene;
    private RaceView currentRace;

    @Override
    public void start(Stage stage) {
        try {
            Platform.setImplicitExit(false);
            Rectangle2D screen = Screen.getPrimary().getVisualBounds();
            double width = Math.min(Track.WIDTH, screen.getWidth());
            double height = Math.min(Track.HEIGHT + 110, screen.getHeight() - 40);

            scene = new Scene(new Pane(), width, height);
            stage.setTitle("Top-Down Racing");
            stage.setScene(scene);
            stage.setOnCloseRequest(e -> Platform.exit());
            stage.show();
            stage.centerOnScreen();
            stage.toFront();
            stage.requestFocus();
            showMenu();
        } catch (Throwable error) {
            writeRuntimeError(error);
            Label errorLabel = new Label("The game could not start:\n" + error);
            errorLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: red; -fx-padding: 24;");
            scene.setRoot(errorLabel);
        }
    }

    private void writeRuntimeError(Throwable error) {
        StringWriter text = new StringWriter();
        error.printStackTrace(new PrintWriter(text));
        try {
            Files.write(Paths.get("runtime_error.log"),
                    text.toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception ignored) {
            // Keep the game from hiding the original startup error.
        }
    }

    private void showMenu() {
        stopRace();
        scene.setRoot(new SelectionView(this::startRace));
    }

    private void startRace(RaceConfig config) {
        stopRace();
        currentRace = new RaceView(scene, config,
                () -> startRace(config),
                this::showMenu);
        scene.setRoot(currentRace);
        currentRace.start();
    }

    private void stopRace() {
        if (currentRace != null) {
            currentRace.stop();
            currentRace = null;
        }
    }
}
