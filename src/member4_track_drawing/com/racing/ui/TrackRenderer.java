    public TrackRenderer(GraphicsContext gc) {
        circuit = new CircuitPainter(gc);
        objects = new ObjectPainter(gc);
        vehicles = new VehiclePainter(gc);
    }
