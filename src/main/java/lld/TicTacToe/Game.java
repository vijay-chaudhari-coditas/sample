package lld.TicTacToe;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Game {
    Deque<Player> players;
    GameBoard gameBoard;

    void initializeGame() {
        players = new LinkedList<>();

        PlayingPieceX playingPieceX = new PlayingPieceX(PieceType.X);
        Player player1 = new Player("Vijay", playingPieceX);

        PlayingPieceO playingPieceO = new PlayingPieceO(PieceType.O);
        Player player2 = new Player("Kalpesh", playingPieceO);

        players.add(player1);
        players.add(player2);

        gameBoard = new GameBoard(3);
    }

    public String startGame() {
        boolean noWinner = true;
        Scanner scanner = new Scanner(System.in);
        while(noWinner) {
            Player playerTurn = players.removeFirst();
            List<Pair<Integer, Integer>> freeCells = gameBoard.getFreeCells();
            if(freeCells.isEmpty()) {
                noWinner = false;
                continue;
            }
            System.out.println("Enter row and col: ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            boolean pieceAddedSuccessfully = gameBoard.addPiece(row, col, playerTurn.playingPiece);
            if(!pieceAddedSuccessfully) {
                System.out.println("Invalid move!");
                players.addFirst(playerTurn);
                continue;
            }
            players.addLast(playerTurn);
            boolean isWinner = isThereWinner(row, col, playerTurn.getPlayingPiece().pieceType);
            if(isWinner) {
                return playerTurn.getName();
            }
        }
        return "tie";
    }

    public boolean isThereWinner(int row, int col, PieceType pieceType) {
        boolean rowMatch = true, colMatch =true, diagonalMatch=true, antiDiagonalMatch=true;

        for(int i=0; i< gameBoard.size; i++) {
            if(gameBoard.board[row][i] == null || gameBoard.board[row][i].pieceType != pieceType) {
                rowMatch = false;
                break;
            }
        }

        for(int i=0; i< gameBoard.size; i++) {
            if(gameBoard.board[i][col] == null || gameBoard.board[row][i].pieceType != pieceType) {
                colMatch = false;
                break;
            }
        }

        for(int i=0,j=0; i<gameBoard.size; i++,j++) {
            if (gameBoard.board[i][j] == null || gameBoard.board[i][j].pieceType != pieceType) {
                diagonalMatch = false;
                break;
            }
        }

        for(int i=0, j=gameBoard.size-1; i<gameBoard.size; i++,j--) {
            if (gameBoard.board[i][j] == null || gameBoard.board[i][j].pieceType != pieceType) {
                antiDiagonalMatch = false;
                break;
            }
        }

        return rowMatch || colMatch || diagonalMatch || antiDiagonalMatch;

    }

}
