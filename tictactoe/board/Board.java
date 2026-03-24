package tictactoe.board;

import tictactoe.piece.Piece;

public class Board {
    private int size;
    private Piece[][] grid;

    public Board(int size) {
        this.size = size;
        this.grid = new Piece[size][size];
    }

    public int getSize() {
        return size;
    }

    public Piece getPiece(int row, int col) {
        return grid[row][col];
    }

    public void placePiece(int row, int col, Piece piece) {
        grid[row][col] = piece;
    }

    public boolean isFull() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (grid[row][col] == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isCellEmpty(int row, int col) {
        return grid[row][col] == null;
    }

    public void printBoard() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Piece piece = grid[row][col];
                if (piece == null) {
                    System.out.print("-");
                } else {
                    System.out.print(piece.getPieceType());
                }
                System.out.print(" ");
            }
            System.out.println();
        }

    }

}
