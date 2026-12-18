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
