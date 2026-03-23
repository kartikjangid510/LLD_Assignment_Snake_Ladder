package com.snakeandladder;

import com.snakeandladder.board.Board;
import com.snakeandladder.dice.Dice;
import com.snakeandladder.model.Player;
import com.snakeandladder.strategy.MoveStrategy;

import java.util.Queue;

/**
 * Core game loop and orchestrator. Depends on abstractions (MoveStrategy) and composition.
 */
public class Game {
    private final Board board;
    private final Queue<Player> players;
    private final Dice dice;
    private final MoveStrategy moveStrategy;
    private final int winningPosition;

    public Game(Board board, Queue<Player> players, Dice dice, MoveStrategy moveStrategy) {
        this.board = board;
        this.players = players;
        this.dice = dice;
        this.moveStrategy = moveStrategy;
        this.winningPosition = board.getSize();
    }

    public Board getBoard() {
        return board;
    }

    /**
     * Start the game loop. Continues until a player reaches exactly the winning position.
     */
    public void startGame() {
        System.out.println("Starting Snake and Ladder!");
        System.out.println("Players: " + players.size() + ", Board size: " + winningPosition);

        while (!players.isEmpty()) {
            Player player = players.poll();
            int roll = dice.roll();
            System.out.printf("%s rolled a %d%n", player.getName(), roll);

            int currentPos = player.getCurrentPosition();

            // Delegate all movement logic to strategy (overshoot, snake, ladder)
            int nextPos = moveStrategy.getNextPosition(currentPos, roll, board);

            // Minimal, consistent output: roll and movement
            if (nextPos == currentPos) {
                System.out.printf("%s rolled %d and stays at %d%n", player.getName(), roll, currentPos);
            } else {
                System.out.printf("%s rolled %d and moves from %d to %d%n", player.getName(), roll, currentPos, nextPos);
            }

            player.setCurrentPosition(nextPos);

            if (nextPos == winningPosition) {
                System.out.printf("%s wins the game!%n", player.getName());
                break;
            }

            players.offer(player);
        }
    }
}
