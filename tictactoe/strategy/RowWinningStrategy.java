package tictactoe.strategy;

import tictactoe.board.Board;
import tictactoe.game.Move;
import tictactoe.piece.Piece;

public class RowWinningStrategy implements WinningStrategy {

    public boolean checkWinner(Board board, Move move) {
        int row = move.getRow();
        Piece piece = move.getPiece();

        for (int col = 0; col < board.getSize(); col++) {
            if (board.getPiece(row, col) != piece) {
                return false;
            }
        }
        return true;
    }
}