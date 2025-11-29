
package com.mycompany.nqueen;

public class Board {
    public int size;
    public int[][] board = null; 
    public Board(int Size)
    {
        size = Size;
        board = new int[size][size];
    }
    
    public int[][] getBoard()
    {
        return board;
    }
    public int getSize()
    {
        return size;
    }
    public void SetSolvedBoard(int [][] SolvedBoard)
    {
        this.board = SolvedBoard;
    }
}
