package tictactoe.game;

import java.util.List;

import tictactoe.board.Board;
import tictactoe.player.Player;
import tictactoe.strategy.WinningStrategy;

public class Game {

    private Board board;
    private List<Player> players;
    private int currentPlayerIndex;
    private GameState gameState;
    private List<WinningStrategy> strategies;
    private Player winner;

    public Game(int size, List<Player> players, List<WinningStrategy> winningStrategies) {
        this.board = new Board(size);
        this.players = players;
        this.strategies = winningStrategies;
        this.currentPlayerIndex = 0;
        this.gameState = GameState.IN_PROGRESS;
    }

    public void makeMove(int row, int col) {
        Player player = players.get(currentPlayerIndex);

        if ( row >= board.getSize() || col >= board.getSize() || !board.isCellEmpty(row, col)) {
            System.out.println("Invalid move!");
            return;
        }

        board.placePiece(row, col, player.getPiece());
        Move move = new Move(row, col, player, player.getPiece());

        for (WinningStrategy strategy : strategies) {
            if (strategy.checkWinner(board, move)) {
                gameState = GameState.WIN;
                winner = player;
                return;
            }
        }

        if (board.isFull()) {
            gameState = GameState.DRAW;
            return;
        }

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public void printBoard() {
        board.printBoard();
    }

    public GameState getGameState() {
        return gameState;
    }

    public Player getWinner() {
        return winner;
    }

}