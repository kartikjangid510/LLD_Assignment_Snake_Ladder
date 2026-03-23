package com.snakeandladder.board;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents the game board. Holds mapping for snakes and ladders.
 */
public class Board {
    private final int size;
    private final Map<Integer, Integer> snakes;
    private final Map<Integer, Integer> ladders;

    public Board(int size, Map<Integer, Integer> snakes, Map<Integer, Integer> ladders) {
        this.size = size;
        // Defensive copy to preserve internal immutability
        this.snakes = new HashMap<>(snakes == null ? Collections.emptyMap() : snakes);
        this.ladders = new HashMap<>(ladders == null ? Collections.emptyMap() : ladders);
    }

    public int getSize() {
        return size;
    }

    public Map<Integer, Integer> getSnakes() {
        return Collections.unmodifiableMap(snakes);
    }

    public Map<Integer, Integer> getLadders() {
        return Collections.unmodifiableMap(ladders);
    }

    /**
     * If the position is a start of a snake or ladder, return the destination.
     * Otherwise return the same position.
     */
    public int getNextPosition(int position) {
        if (snakes.containsKey(position)) {
            return snakes.get(position);
        }
        if (ladders.containsKey(position)) {
            return ladders.get(position);
        }
        return position;
    }
}
