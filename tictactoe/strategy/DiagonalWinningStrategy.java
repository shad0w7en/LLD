package tictactoe.strategy;

import tictactoe.board.Board;
import tictactoe.game.Move;
import tictactoe.piece.Piece;

public class DiagonalWinningStrategy implements WinningStrategy {

    public boolean checkWinner(Board board, Move move) {
        int n = board.getSize();
        Piece piece = move.getPiece();

        boolean left = true, right = true;

        for (int i = 0; i < n; i++) {
            if (board.getPiece(i, i) != piece) left = false;
            if (board.getPiece(i, n - i - 1) != piece) right = false;
        }

        return left || right;
    }
}