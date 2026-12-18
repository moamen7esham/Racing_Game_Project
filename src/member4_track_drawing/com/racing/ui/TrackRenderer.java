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
        circuit.drawCheckpoints(track, race);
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
