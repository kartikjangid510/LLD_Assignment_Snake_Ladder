package com.snakeandladder.factory;

import com.snakeandladder.Game;
import com.snakeandladder.board.Board;
import com.snakeandladder.dice.Dice;
import com.snakeandladder.model.Player;
import com.snakeandladder.strategy.MoveStrategy;
import com.snakeandladder.strategy.NormalMoveStrategy;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Factory to assemble a Game object with required dependencies.
 */
public class GameFactory {

    public static Game createGame(int boardSize, List<String> playerNames, int numSnakes, int numLadders) {
        Board board = BoardFactory.createBoard(boardSize, numSnakes, numLadders);

        Queue<Player> queue = new LinkedList<>();
        int id = 1;
        for (String name : playerNames) {
            queue.offer(new Player(id++, name));
        }

        Dice dice = new Dice();
        MoveStrategy strategy = new NormalMoveStrategy();

        return new Game(board, queue, dice, strategy);
    }
}
