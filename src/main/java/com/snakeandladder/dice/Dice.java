package com.snakeandladder.dice;

import java.util.Random;

/**
 * Dice abstraction. Single responsibility: produce a roll value.
 */
public class Dice {
    private final Random random;
    private final int faces;

    public Dice() {
        this(6);
    }

    public Dice(int faces) {
        this.faces = faces;
        this.random = new Random();
    }

    public int roll() {
        return random.nextInt(faces) + 1;
    }
}
