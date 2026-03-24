package tictactoe.strategy;

import tictactoe.board.Board;
import tictactoe.game.Move;
import tictactoe.piece.Piece;

public class ColumnWinningStrategy implements WinningStrategy {

    public boolean checkWinner(Board board, Move move) {
        int col = move.getCol();
        Piece piece = move.getPiece();

        for (int row = 0; row < board.getSize(); row++) {
            if (board.getPiece(row, col) != piece) {
                return false;
            }
        }
        return true;
    }

}