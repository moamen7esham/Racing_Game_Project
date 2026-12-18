package com.racing.ui;

import com.racing.model.Player;
import com.racing.model.Vehicle;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;

class HudPanel extends VBox {
    private final Label title = new Label();
    private final Label lap = new Label();
    private final Label speed = new Label();
    private final Label status = new Label();
    private final ProgressBar speedBar = new ProgressBar(0);

    HudPanel(String colorHex, Pos alignment) {
        super(3);
        setAlignment(alignment);
        setPadding(new Insets(6, 12, 6, 12));
        setPrefWidth(300);
        setStyle("-fx-background-color: rgba(255,255,255,0.04); -fx-background-radius: 10;"
                + "-fx-border-color: " + colorHex + "; -fx-border-width: 2; -fx-border-radius: 10;");

        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: " + colorHex + ";");
        lap.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #e6edf3;");
        speed.setStyle("-fx-text-fill: #8b949e;");
        status.setStyle("-fx-font-weight: bold; -fx-text-fill: #00f5d4;");
        speedBar.setPrefWidth(180);
        speedBar.setStyle("-fx-accent: " + colorHex + ";");

        getChildren().addAll(title, lap, speedBar, speed, status);
    }

    void update(Player player, int totalLaps, int checkpointCount) {
        Vehicle v = player.getVehicle();
        int currentLap = Math.min(v.getLapsCompleted() + 1, totalLaps);
        title.setText(player.getName() + " - " + v.getName());
        lap.setText("Lap " + currentLap + "/" + totalLaps
                + "  -  CP " + v.getCheckpointIndex() + "/" + checkpointCount);
        double kmh = Math.abs(v.getSpeed()) * 0.5;
        speed.setText((int) kmh + " km/h" + (v.getSpeed() < -1 ? "  (reverse)" : ""));
        speedBar.setProgress(Math.min(1.0,
                Math.abs(v.getSpeed()) / (v.getMaxSpeed() * Vehicle.BOOST_MULTIPLIER)));
        status.setText(v.isOutOfControl() ? "SLIDING!" : v.isBoosted() ? "BOOST!" : " ");
    }
}