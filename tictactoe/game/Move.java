package tictactoe.game;

import tictactoe.piece.Piece;
import tictactoe.player.Player;

public class Move {
    private int row;
    private int col;
    private Player player;
    private Piece piece;

    public Move(int row, int col, Player player, Piece piece) {
        this.col = col;
        this.row = row;
        this.player = player;
        this.piece = piece;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Piece getPiece() {
        return piece;
    }

    public Player getPlayer() {
        return player;
    }
}