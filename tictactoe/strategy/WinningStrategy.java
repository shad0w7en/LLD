package tictactoe.strategy;

import tictactoe.board.Board;
import tictactoe.game.Move;

public interface WinningStrategy {
    boolean checkWinner(Board board, Move move);
}