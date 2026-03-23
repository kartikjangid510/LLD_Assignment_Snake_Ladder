package com.snakeandladder.strategy;

import com.snakeandladder.board.Board;

/**
 * Strategy interface for computing next position based on current position and dice value.
 * The strategy receives the Board so it can apply snakes/ladders and overshoot rules.
 */
public interface MoveStrategy {
    /**
     * Compute the next position for a player from currentPosition after a dice roll.
     * Implementations must use the provided Board to determine final position.
     */
    int getNextPosition(int currentPosition, int diceValue, Board board);
}
