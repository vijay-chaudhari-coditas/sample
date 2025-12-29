package designpatterns.tictactoe;

public class Pair<T,TT> {
    T row;
    TT col;

    public Pair(T row, TT col) {
        this.row = row;
        this.col = col;
    }
}
