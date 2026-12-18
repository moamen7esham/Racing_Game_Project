package com.racing.ui;

import com.racing.model.Bike;
import com.racing.model.Player;
import com.racing.model.SportsCar;
import com.racing.model.Truck;
import com.racing.model.Vehicle;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

class VehiclePainter {
    private final GraphicsContext gc;

    VehiclePainter(GraphicsContext gc) {
        this.gc = gc;
    }
    static void drawVehiclePreview(GraphicsContext g, Vehicle v, Color color, double cx, double cy, double scale) {
        g.save();
        g.translate(cx, cy);
        g.scale(scale, scale);
        double length = v.getLength();
        double width = v.getWidth();
        if (v instanceof Truck) {
            drawTruck(g, length, width, color);
        } else if (v instanceof Bike) {
            drawBike(g, length, width, color);
        } else {
            drawSportsCar(g, length, width, color);
        }
        g.restore();
    }
    void drawVehicle(Player player, Color color) {
        Vehicle v = player.getVehicle();
        double length = v.getLength();
        double width = v.getWidth();

        gc.save();
        gc.translate(v.getX(), v.getY());
        gc.rotate(Math.toDegrees(v.getHeading()));

        if (v.isOutOfControl()) {
            gc.setFill(Color.color(0.8, 0.8, 0.85, 0.35));
            gc.fillOval(-length / 2 - 14, -width / 2 - 4, 14, 14);
            gc.fillOval(-length / 2 - 22, width / 2 - 10, 12, 12);
        }

        if (v.isBoosted()) {
            gc.setFill(Color.web("#00f5d4"));
            gc.fillPolygon(
                    new double[]{-length / 2, -length / 2 - 22, -length / 2},
                    new double[]{-width / 3, 0, width / 3}, 3);
            gc.setFill(Color.WHITE);
            gc.fillPolygon(
                    new double[]{-length / 2, -length / 2 - 12, -length / 2},
                    new double[]{-width / 5, 0, width / 5}, 3);
        }

        if (v instanceof Truck) {
            drawTruck(gc, length, width, color);
        } else if (v instanceof Bike) {
            drawBike(gc, length, width, color);
        } else {
            drawSportsCar(gc, length, width, color);
        }

        if (v.isOutOfControl()) {
            gc.setStroke(Color.YELLOW);
            gc.setLineWidth(2);
            gc.setLineDashes(6, 4);
            gc.strokeOval(-length / 2 - 6, -length / 2 - 6, length + 12, length + 12);
            gc.setLineDashes((double[]) null);
        }
        gc.restore();

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(player.getName().replace("Player ", "P"), v.getX(), v.getY() - length / 2 - 8);
    }
    private static void drawSportsCar(GraphicsContext g, double length, double width, Color color) {
        g.setFill(Color.BLACK);
        g.fillRect(-length * 0.35, -width / 2 - 2, length * 0.22, 3);
        g.fillRect(-length * 0.35, width / 2 - 1, length * 0.22, 3);
        g.fillRect(length * 0.18, -width / 2 - 2, length * 0.22, 3);
        g.fillRect(length * 0.18, width / 2 - 1, length * 0.22, 3);

        g.setFill(color);
        g.fillRoundRect(-length / 2, -width / 2, length, width, 12, 12);
        g.setStroke(Color.WHITE);
        g.setLineWidth(1.5);
        g.strokeRoundRect(-length / 2, -width / 2, length, width, 12, 12);

        g.setFill(Color.color(1, 1, 1, 0.85));
        g.fillRect(-length / 2 + 4, -3, length - 8, 2);
        g.fillRect(-length / 2 + 4, 1, length - 8, 2);

        g.setFill(Color.web("#0d1117"));
        g.fillRoundRect(-length * 0.05, -width / 2 + 3, length * 0.28, width - 6, 6, 6);

        g.setFill(color.darker());
        g.fillRect(-length / 2 - 2, -width / 2 + 1, 5, width - 2);

        g.setFill(Color.web("#fff3b0"));
        g.fillRect(length / 2 - 4, -width / 2 + 2, 4, 5);
        g.fillRect(length / 2 - 4, width / 2 - 7, 4, 5);
    }
    private static void drawTruck(GraphicsContext g, double length, double width, Color color) {
        g.setFill(Color.BLACK);
        g.fillRect(-length * 0.38, -width / 2 - 3, length * 0.25, 4);
        g.fillRect(-length * 0.38, width / 2 - 1, length * 0.25, 4);
        g.fillRect(length * 0.15, -width / 2 - 3, length * 0.25, 4);
        g.fillRect(length * 0.15, width / 2 - 1, length * 0.25, 4);

        g.setFill(color.darker());
        g.fillRoundRect(-length / 2, -width / 2, length * 0.62, width, 4, 4);
        g.setStroke(Color.BLACK);
        g.setLineWidth(2);
        g.strokeRoundRect(-length / 2, -width / 2, length * 0.62, width, 4, 4);

        g.setFill(color);
        g.fillRoundRect(length * 0.12, -width / 2 + 1, length * 0.38, width - 2, 6, 6);
        g.strokeRoundRect(length * 0.12, -width / 2 + 1, length * 0.38, width - 2, 6, 6);

        g.setFill(Color.web("#0d1117"));
        g.fillRect(length * 0.28, -width / 2 + 4, length * 0.16, width - 8);

        g.setFill(Color.web("#fff3b0"));
        g.fillRect(length / 2 - 3, -width / 2 + 3, 3, 6);
        g.fillRect(length / 2 - 3, width / 2 - 9, 3, 6);
    }
    private static void drawBike(GraphicsContext g, double length, double width, Color color) {
        g.setFill(Color.BLACK);
        g.fillRoundRect(-length / 2, -3, length * 0.3, 6, 3, 3);
        g.fillRoundRect(length / 2 - length * 0.3, -3, length * 0.3, 6, 3, 3);

        g.setFill(color);
        g.fillRoundRect(-length * 0.35, -width / 2, length * 0.7, width, 8, 8);
        g.setStroke(Color.WHITE);
        g.setLineWidth(1.5);
        g.strokeRoundRect(-length * 0.35, -width / 2, length * 0.7, width, 8, 8);

        g.setStroke(Color.LIGHTGRAY);
        g.setLineWidth(2.5);
        g.strokeLine(length * 0.15, -width / 2 - 4, length * 0.15, width / 2 + 4);

        g.setFill(Color.web("#0d1117"));
        g.fillOval(-length * 0.15, -width * 0.35, length * 0.25, width * 0.7);

        g.setFill(Color.web("#fff3b0"));
        g.fillOval(length * 0.32, -2.5, 4, 5);
    }
}
