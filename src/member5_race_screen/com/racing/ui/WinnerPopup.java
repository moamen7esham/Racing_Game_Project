package com.racing.ui;

import com.racing.model.Player;
import com.racing.model.Race;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

class WinnerPopup extends VBox p
{
    private final Label winnerName = new Label();
    private final Label winnerTime = new Label();

    WinnerPopup(Runnable onRestart, Runnable onMenu) {
        super(14);
        Label heading = new Label("WINNER!");
        heading.setStyle("-fx-font-size: 40px; -fx-font-weight: bold; -fx-text-fill: #00f5d4;");
        winnerName.setStyle("-fx-font-size: 26px; -fx-text-fill: #e6edf3; -fx-font-weight: bold;");
        winnerTime.setStyle("-fx-font-size: 20px; -fx-text-fill: #8b949e;");

        Button restart = new Button("Restart");
        Button menu = new Button("Back to Menu");
        String buttonStyle = "-fx-font-size: 18px; -fx-font-weight: bold; -fx-padding: 8 24; -fx-background-radius: 8;";
        restart.setStyle(buttonStyle + "-fx-background-color: #00f5d4; -fx-text-fill: #0d1117;");
        menu.setStyle(buttonStyle + "-fx-background-color: #ff2a6d; -fx-text-fill: white;");
        restart.setOnAction(e -> onRestart.run());
        menu.setOnAction(e -> onMenu.run());

        HBox buttons = new HBox(16, restart, menu);
        buttons.setAlignment(Pos.CENTER);

        getChildren().addAll(heading, winnerName, winnerTime, buttons);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(28, 48, 28, 48));
        setStyle("-fx-background-color: rgba(13,17,23,0.95); -fx-background-radius: 16;"
                + "-fx-border-color: #00f5d4; -fx-border-width: 3; -fx-border-radius: 16;");
        setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        setVisible(false);
    }

    void show(Player winner) {
        winnerName.setText(winner.getName() + "  (" + winner.getVehicle().getName() + ")");
        winnerTime.setText("Total time: " + Race.formatTime(winner.getFinishTime()));
        setVisible(true);
    }

}
