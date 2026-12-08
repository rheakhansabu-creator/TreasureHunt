package com.example.game.demo.model;


public class Player {

    
    private Long id;
    private String name;
    private int score ;

    public Player() {
    }

    public Player(String name) {
        this.name = name;
        this.score = 0;
    }
    public void setId(Long id) {
    this.id = id;
}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
