package com.racing.ui;

import com.racing.model.TrackObject;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

class ObjectPainter {
    private final GraphicsContext gc;

    ObjectPainter(GraphicsContext gc) {
        this.gc = gc;
    }
    void drawObject(TrackObject o) {
        double x = o.getX();
        double y = o.getY();
        double w = o.getWidth();
        double h = o.getHeight();
        switch (o.getType()) {
            case OBSTACLE:
                gc.setFill(Color.web("#ff5400"));
                gc.fillPolygon(
                        new double[]{x, x + w / 2, x, x - w / 2},
                        new double[]{y - h / 2, y, y + h / 2, y}, 4);
                gc.setStroke(Color.WHITE);
                gc.setLineWidth(2);
                gc.strokePolygon(
                        new double[]{x, x + w / 2, x, x - w / 2},
                        new double[]{y - h / 2, y, y + h / 2, y}, 4);
                break;
            case BOOST:
                gc.setFill(Color.web("#00f5d4"));
                gc.fillRoundRect(x - w / 2, y - h / 2, w, h, 8, 8);
                gc.setStroke(Color.WHITE);
                gc.setLineWidth(2);
                gc.strokeRoundRect(x - w / 2, y - h / 2, w, h, 8, 8);
                gc.setFill(Color.web("#0d1117"));
                gc.setFont(Font.font("Arial", FontWeight.BOLD, 20));
                gc.setTextAlign(TextAlignment.CENTER);
                gc.fillText(">>>", x, y + 7);
                break;
            case OIL_SPILL:
                gc.setFill(Color.color(0.02, 0.02, 0.04, 0.95));
                gc.fillOval(x - w / 2, y - h / 2, w, h);
                gc.setStroke(Color.web("#9b5de5", 0.6));
                gc.setLineWidth(2);
                gc.strokeOval(x - w / 2 + 3, y - h / 2 + 3, w - 6, h - 6);
                break;
            default:
                break;
        }
    }
}
