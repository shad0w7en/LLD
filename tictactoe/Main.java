package tictactoe;

import java.util.*;
import tictactoe.game.*;
import tictactoe.player.*;
import tictactoe.piece.*;
import tictactoe.strategy.*;

public class Main {
    public static void main(String[] args) {

        List<Player> players = new ArrayList<>();
        players.add(new Player("P1", new Piece(PieceType.X)));
        players.add(new Player("P2", new Piece(PieceType.O)));

        List<WinningStrategy> strategies = Arrays.asList(
                new RowWinningStrategy(),
                new ColumnWinningStrategy(),
                new DiagonalWinningStrategy()
        );

        Game game = new Game(3, players, strategies);

        Scanner sc = new Scanner(System.in);

        while (game.getGameState() == GameState.IN_PROGRESS) {
            System.out.println("Enter row and col:");
            int row = sc.nextInt();
            int col = sc.nextInt();

            game.makeMove(row, col);
            game.printBoard();
        }

        System.out.println("Game Over!");
        if (game.getWinner() != null) {
            System.out.println("Winner: " + game.getWinner().getName());
        } else {
            System.out.println("It's a Draw!");
        }
    }
}