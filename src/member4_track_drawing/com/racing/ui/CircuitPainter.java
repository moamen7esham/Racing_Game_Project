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
    private void drawIslandDetails(Rect island) {
        gc.setStroke(Color.web("#ff2a6d", 0.3));
        gc.setLineWidth(2);
        gc.strokeRoundRect(island.getX() + 14, island.getY() + 14,
                island.getWidth() - 28, island.getHeight() - 28, 40, 40);

        gc.setFill(Color.web("#0d1117"));
        gc.fillRoundRect(island.getCenterX() - 155, island.getCenterY() - 45, 310, 90, 20, 20);
        gc.setStroke(Color.web("#ff2a6d", 0.7));
        gc.setLineWidth(2);
        gc.strokeRoundRect(island.getCenterX() - 155, island.getCenterY() - 45, 310, 90, 20, 20);

        gc.setFill(Color.web("#e6edf3", 0.85));
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("NEON ARENA", island.getCenterX(), island.getCenterY() - 4);

        gc.setFill(Color.web("#ff2a6d", 0.9));
        gc.setFont(Font.font("Monospaced", FontWeight.BOLD, 13));
        gc.fillText("RESTRICTED ZONE", island.getCenterX(), island.getCenterY() + 20);
    }
    private void drawRoadArrows(Rect outer, Rect island) {
        gc.setFill(Color.color(1, 1, 1, 0.14));
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 34));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(">>>", (outer.getCenterX() + 220), (island.getMaxY() + outer.getMaxY()) / 2 + 12);
        gc.fillText("<<<", (outer.getCenterX() - 60), (outer.getY() + island.getY()) / 2 + 12);
    }
    private void drawKerb(Rect r, Color accent, double arc) {
        gc.setLineWidth(5);
        gc.setStroke(accent);
        gc.setLineDashes(20, 20);
        gc.strokeRoundRect(r.getX(), r.getY(), r.getWidth(), r.getHeight(), arc, arc);
        gc.setStroke(Color.web("#e6edf3"));
        gc.setLineDashOffset(20);
        gc.strokeRoundRect(r.getX(), r.getY(), r.getWidth(), r.getHeight(), arc, arc);
        gc.setLineDashOffset(0);
        gc.setLineDashes((double[]) null);
    }
    private void drawFinishLine(Rect line) {
        double cell = 10;
        int cols = (int) Math.round(line.getWidth() / cell);
        int rows = (int) Math.round(line.getHeight() / cell);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                gc.setFill((row + col) % 2 == 0 ? Color.WHITE : Color.web("#0d1117"));
                gc.fillRect(line.getX() + col * cell, line.getY() + row * cell, cell, cell);
            }
        }
    }
