package com.example.game.demo.model;

public class Treasure {

    private Long id;
    private String name;
    private int x;
    private int y;
    private int points;
    private boolean collected;
    private Long collectedBy;

    public Treasure() {
    }

    public Treasure(Long id, String name, int x, int y,
                    int points, boolean collected, Long collectedBy) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.points = points;
        this.collected = collected;
        this.collectedBy = collectedBy;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getPoints() {
        return points;
    }

    public boolean isCollected() {
        return collected;
    }

    public Long getCollectedBy() {
        return collectedBy;
    }

    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    public void setCollectedBy(Long collectedBy) {
        this.collectedBy = collectedBy;
    }
}
