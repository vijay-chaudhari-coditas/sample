package lld.TicTacToe;

import java.util.ArrayList;
import java.util.List;

class Pair<T, TT> {
    T row;
    TT col;
    Pair(T row, TT col) {
        this.row = row;
        this.col = col;
    }
}

public class GameBoard {
    int size;
    PlayingPiece[][] board;
    GameBoard(int size) {
        this.size = size;
        board = new PlayingPiece[size][size];
    }

    boolean addPiece(int row, int col, PlayingPiece playingPiece) {
        if(board[row][col] != null) {
            board[row][col] = playingPiece;
            return true;
        }
        return false;
    }

    List<Pair<Integer, Integer>> getFreeCells() {
        List<Pair<Integer, Integer>> freeCells = new ArrayList<>();
        for(int i=0; i<size; i++) {
            for(int j=0; j<size; j++) {
                if(board[i][j] == null) {
                    freeCells.add(new Pair<>(i,j));
                }
            }
        }
        return freeCells;
    }
}
