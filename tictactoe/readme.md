

Tic Tac Toe

Requirements

1.The Game should be played on 3x3 grid
2.Two players take turn making their symbols (X,O) on the grid
3.The first player to get three of their symbols in a row wins the game
4.If all the cells on the grid are filled and no player has won , the game will end in draw
5.The game should have interface to display the grid and allow players to make their moves.
6.The game should should handle player turns and validate moves to ensure they are legal
7.The game should detect and annouce the winner or draw at the end of the game


Board
    -Board.java
Game
    -Game.java
    -GameState.java
    -Move.java
Player
    -Player.java
    -BotPlayer.java
Piece
    -Piece.java
    -PieceType.java
Strategy
    -WinningStrategy.java
    -RowWinningStrategy.java
    -ColumanWinningStrategy.java
    -DiagonalStrategy.java
