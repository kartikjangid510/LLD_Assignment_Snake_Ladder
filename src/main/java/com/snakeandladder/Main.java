package com.snakeandladder;

import com.snakeandladder.factory.GameFactory;

import java.util.Arrays;
import java.util.List;

/**
 * Main runner to demonstrate the Snake and Ladder game.
 */
public class Main {
    public static void main(String[] args) {
        List<String> playerNames;
        if (args != null && args.length > 0) {
            playerNames = Arrays.asList(args);
        } else {
            playerNames = Arrays.asList("Alice", "Bob", "Charlie");
        }

        // Create a game: boardSize=100, snakes=8, ladders=8
        Game game = GameFactory.createGame(100, playerNames, 8, 8);
        game.startGame();
    }
}
