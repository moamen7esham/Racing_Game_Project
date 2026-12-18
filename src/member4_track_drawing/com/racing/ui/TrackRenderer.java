package com.racing.ui;

import com.racing.model.Race;
import com.racing.model.Track;
import com.racing.model.TrackObject;
import com.racing.model.Vehicle;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class TrackRenderer {
    public static final String[] PLAYER_COLORS = {"#00f5d4", "#ff2a6d"};

    private final CircuitPainter circuit;
    private final ObjectPainter objects;
    private final VehiclePainter vehicles;
    private boolean debug;

    public TrackRenderer(GraphicsContext gc) {
        circuit = new CircuitPainter(gc);
        objects = new ObjectPainter(gc);
        vehicles = new VehiclePainter(gc);
    }

    public void toggleDebug() {
        debug = !debug;
    }

    public void render(Race race) {
        Track track = race.getTrack();
        circuit.drawTrack(track);
        if (debug) {
            circuit.drawCheckpoints(track, race);
        }
        for (TrackObject object : track.getObjects()) {
            if (object.isActive()) {
                objects.drawObject(object);
            }
        }
        for (int i = 0; i < race.getPlayers().size(); i++) {
            vehicles.drawVehicle(race.getPlayers().get(i), Color.web(PLAYER_COLORS[i % PLAYER_COLORS.length]));
        }
    }

    public static void drawVehiclePreview(GraphicsContext g, Vehicle v, Color color, double cx, double cy, double scale) {
        VehiclePainter.drawVehiclePreview(g, v, color, cx, cy, scale);
    }
}
