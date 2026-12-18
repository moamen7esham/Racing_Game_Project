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

}
