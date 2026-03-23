package com.snakeandladder.factory;

import com.snakeandladder.board.Board;
// models are not required here directly; Board holds mappings

import java.util.*;

/**
 * Factory to create a Board with random snakes and ladders.
 * Ensures snakes and ladders do not overlap.
 */
public class BoardFactory {

    public static Board createBoard(int size, int numSnakes, int numLadders) {
        if (size < 10) {
            throw new IllegalArgumentException("Board size must be at least 10");
        }

        Random random = new Random();
        Map<Integer, Integer> snakes = new HashMap<>();
        Map<Integer, Integer> ladders = new HashMap<>();
        Set<Integer> occupied = new HashSet<>();

        int attempts = 0;
        // place snakes: start > end
        while (snakes.size() < numSnakes && attempts < Math.max(5000, numSnakes * 100)) {
            attempts++;
            int start = random.nextInt(size - 2) + 2; // 2..size-1
            int end = random.nextInt(start - 1) + 1; // 1..start-1

            if (start <= end) continue;
            if (occupied.contains(start) || occupied.contains(end)) continue;
            // avoid first cell and last cell as start
            if (start == size || start == 1) continue;

            snakes.put(start, end);
            occupied.add(start);
            occupied.add(end);
        }

        attempts = 0;
        // place ladders: start < end
        while (ladders.size() < numLadders && attempts < Math.max(5000, numLadders * 100)) {
            attempts++;
            int start = random.nextInt(size - 1) + 1; // 1..size-1
            int end = random.nextInt(size - start) + start + 1; // start+1..size

            if (start >= end) continue;
            if (occupied.contains(start) || occupied.contains(end)) continue;

            ladders.put(start, end);
            occupied.add(start);
            occupied.add(end);
        }

        System.out.printf("Board created: size=%d, snakes=%d, ladders=%d%n", size, snakes.size(), ladders.size());

        if (snakes.size() < numSnakes) {
            System.err.printf("Warning: requested %d snakes but only placed %d due to collisions/space.%n",
                numSnakes, snakes.size());
        }
        if (ladders.size() < numLadders) {
            System.err.printf("Warning: requested %d ladders but only placed %d due to collisions/space.%n",
                numLadders, ladders.size());
        }

        return new Board(size, snakes, ladders);
    }
}
