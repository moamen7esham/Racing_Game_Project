package com.racing.ui;

import com.racing.model.Player;
import com.racing.model.Race;
import com.racing.model.Track;
import javafx.animation.AnimationTimer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import java.util.Arrays;
import java.util.List;

public class RaceView extends BorderPane {
    private final Scene scene;
    private final Race race;
    private final Canvas canvas = new Canvas(Track.WIDTH, Track.HEIGHT);
    private final TrackRenderer renderer = new TrackRenderer(canvas.getGraphicsContext2D());
    private final KeyboardControls controls;

    private final HudPanel hud1;
    private final HudPanel hud2;
    private final Label timerLabel = new Label("0:00.00");
    private final Label countdownLabel = new Label();
    private final WinnerPopup winnerPopup;
    private AnimationTimer timer;

    public RaceView(Scene scene, RaceConfig config, Runnable onRestart, Runnable onMenu) {
        this.scene = scene;

        List<Player> players = Arrays.asList(
                new Player("Player 1", config.getPlayer1().create()),
                new Player("Player 2", config.getPlayer2().create()));
        race = new Race(Track.createDefault(), players, config.getLaps());

        hud1 = new HudPanel(TrackRenderer.PLAYER_COLORS[0], Pos.CENTER_LEFT);
        hud2 = new HudPanel(TrackRenderer.PLAYER_COLORS[1], Pos.CENTER_RIGHT);

        winnerPopup = new WinnerPopup(onRestart, onMenu);

        setStyle("-fx-background-color: #0d1117;");
        setTop(buildHudBar());
        setCenter(buildStage());

        controls = new KeyboardControls(scene, renderer::toggleDebug);
    }

    private HBox buildHudBar() {
        timerLabel.setStyle("-fx-font-size: 34px; -fx-font-weight: bold; -fx-text-fill: #e6edf3;"
                + "-fx-font-family: 'Monospaced';");
        VBox timerBox = new VBox(timerLabel);
        timerBox.setAlignment(Pos.CENTER);

        Region left = new Region();
        Region right = new Region();
        HBox.setHgrow(left, Priority.ALWAYS);
        HBox.setHgrow(right, Priority.ALWAYS);

        HBox bar = new HBox(12, hud1, left, timerBox, right, hud2);
        bar.setAlignment(Pos.CENTER);
        bar.setPadding(new Insets(8, 14, 8, 14));
        bar.setStyle("-fx-background-color: #161b22; -fx-border-color: #30363d; -fx-border-width: 0 0 2 0;");
        return bar;
    }

    private StackPane buildStage() {
        StackPane stage = new StackPane();
        stage.setStyle("-fx-background-color: #0d1117;");
        stage.setMinSize(0, 0);

        NumberBinding scale = Bindings.min(
                stage.widthProperty().divide(Track.WIDTH),
                stage.heightProperty().divide(Track.HEIGHT));
        canvas.scaleXProperty().bind(scale);
        canvas.scaleYProperty().bind(scale);

        countdownLabel.setStyle("-fx-font-size: 150px; -fx-font-weight: bold; -fx-text-fill: #00f5d4;"
                + "-fx-effect: dropshadow(gaussian, #0d1117, 16, 0.8, 0, 0);");
        countdownLabel.setMouseTransparent(true);

        stage.getChildren().addAll(canvas, countdownLabel, winnerPopup);
        return stage;
    }

    public void start() {
        controls.attach();

        timer = new AnimationTimer() {
            private long last = 0;

            @Override
            public void handle(long now) {
                if (last == 0) {
                    last = now;
                    return;
                }
                double dt = Math.min((now - last) / 1_000_000_000.0, 0.05);
                last = now;
                frame(dt);
            }
        };
        timer.start();
    }

    public void stop() {
        if (timer != null) {
            timer.stop();
        }
        controls.detach();
    }

    private void frame(double dt) {
        List<Player> players = race.getPlayers();
        controls.applyTo(players);

        race.update(dt);
        renderer.render(race);
        updateHud();

        if (race.getState() == Race.State.FINISHED) {
            winnerPopup.show(race.getWinner());
            timer.stop();
        }
    }

    private void updateHud() {
        int checkpointCount = race.getTrack().getCheckpointCount();
        hud1.update(race.getPlayers().get(0), race.getTotalLaps(), checkpointCount);
        hud2.update(race.getPlayers().get(1), race.getTotalLaps(), checkpointCount);
        timerLabel.setText(Race.formatTime(race.getRaceTime()));

        String text = race.getCountdownText();
        countdownLabel.setText(text);
        countdownLabel.setVisible(!text.isEmpty());
    }
}
