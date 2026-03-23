package com.snakeandladder.model;

/**
 * Represents a player in the game.
 * Single responsibility: holds player's identity and position state.
 */
public class Player {
    private final int id;
    private final String name;
    private int currentPosition;

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
        this.currentPosition = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }

    @Override
    public String toString() {
        return name + "(" + id + ")";
    }
}
