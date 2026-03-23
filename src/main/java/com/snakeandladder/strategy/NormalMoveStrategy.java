package com.snakeandladder.strategy;

import com.snakeandladder.board.Board;

/**
 * Normal movement: move forward by dice value, do not move if overshoot, then apply snakes/ladders.
 * All movement rules (overshoot, snakes, ladders) are applied using the Board passed to the strategy.
 */
public class NormalMoveStrategy implements MoveStrategy {

    public NormalMoveStrategy() {
        // no-op; Board is passed into getNextPosition
    }

    @Override
    public int getNextPosition(int currentPosition, int diceValue, Board board) {
        int tentative = currentPosition + diceValue;
        if (tentative > board.getSize()) {
            // overshoot -> stay
            return currentPosition;
        }
        // Apply snake or ladder if present
        return board.getNextPosition(tentative);
    }
}
