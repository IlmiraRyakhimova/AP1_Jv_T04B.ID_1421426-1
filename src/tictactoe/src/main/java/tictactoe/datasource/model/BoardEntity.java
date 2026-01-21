package tictactoe.datasource.model;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Embeddable;
import tictactoe.datasource.converter.BoardArrayConverter;

@Embeddable
public class BoardEntity {

    @Column
    @Convert(converter = BoardArrayConverter.class)
    private int[][] board;

    private static final int SIZE = 3;

    public BoardEntity() {
        this.board = new int[SIZE][SIZE];
    }

    public BoardEntity(int[][] board) {
        this.board = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(board[i], 0, this.board[i], 0, SIZE);
        }
    }

    public int[][] getBoard() {
        int[][] copy = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(board[i], 0, copy[i], 0, SIZE);
        }
        return copy;
    }

    public int getCell(int row, int col) {
        return board[row][col];
    }

    public void setCell(int row, int col, int value) {
        board[row][col] = value;
    }
}
