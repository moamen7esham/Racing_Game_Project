    CircuitPainter(GraphicsContext gc) {
        this.gc = gc;
    }
    void drawTrack(Track track) {
        gc.setFill(BG_OUTER);
        gc.fillRect(0, 0, Track.WIDTH, Track.HEIGHT);

        Rect outer = track.getOuterRoad();
        gc.setFill(ROAD);
        gc.fillRoundRect(outer.getX(), outer.getY(), outer.getWidth(), outer.getHeight(), 45, 45);

        Rect island = track.getIsland();
        gc.setFill(BG_ISLAND);
        gc.fillRoundRect(island.getX(), island.getY(), island.getWidth(), island.getHeight(), 55, 55);

        drawIslandDetails(island);
        drawRoadArrows(outer, island);

        drawKerb(outer, Color.web("#05d9e8"), 45);
        drawKerb(island, Color.web("#ff2a6d"), 55);

        drawTurnBarriers(track.getBarriers(), island);

        drawFinishLine(track.getFinishLine());

        gc.setStroke(Color.web("#30363d"));
        gc.setLineWidth(6);
        gc.strokeRect(0, 0, Track.WIDTH, Track.HEIGHT);
    }

    private void drawTurnBarriers(List<Rect> barriers, Rect island) {
        for (Rect b : barriers) {
            if (b == island) {
                continue;
            }
            gc.setFill(Color.web("#161b22"));
            gc.fillRoundRect(b.getX(), b.getY(), b.getWidth(), b.getHeight(), 16, 16);
            drawKerb(b, Color.web("#ffd60a"), 16);
        }
    }
