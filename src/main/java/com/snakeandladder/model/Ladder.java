package com.snakeandladder.model;

/**
 * Simple value object for a Ladder: start < end.
 */
public class Ladder {
    private final int start;
    private final int end;

    public Ladder(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }
}
