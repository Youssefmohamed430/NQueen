
package com.mycompany.nqueen;

import java.util.HashMap;
import java.util.Map;

public class SolvingNQueenBoard {
    
    public Board board;
    public SolvingNQueenBoard(Board _board)
    {
        this.board = _board;
    }
    
    public void BackTrackingSolver()
    {
        var SolvedBoard = this.board.getBoard();
        int size = this.board.getSize();
        int NumQueens = size;
        boolean [] Columns = new boolean[size];
        Map<Integer, Boolean> PosDiagonal = new HashMap<>();
        Map<Integer, Boolean> NegDiagonal = new HashMap<>();
        
        for(int i = 0 ;i<size;i++)
            Columns[i] = false;
        
        for (int d = -(size - 1); d <= (size - 1); d++) {
            PosDiagonal.put(d, false);
        }
             
        for (int d = 0; d <= 2 * (size - 1); d++) {
            NegDiagonal.put(d, false);
        }
        
        this.board.SetSolvedBoard(BackTrack(0,PosDiagonal,NegDiagonal,Columns,SolvedBoard,size));   
    }
    
    public int[][] BackTrack(int r,Map<Integer, Boolean> PosDiagonal,Map<Integer, Boolean> NegDiagonal,boolean [] Columns,int[][] solvedboard,int n)
    {
        if(r == n)
            return solvedboard; 
        
        for(int c = 0 ; c < n;c++)
        {
            if(Columns[c] || PosDiagonal.get(r-c) || NegDiagonal.get(r+c))
                continue;
            
            solvedboard[r][c] = 1;
            PosDiagonal.put(r-c, true);
            NegDiagonal.put(r+c, true);
            Columns[c] = true;
            
            int[][] result = BackTrack(r + 1, PosDiagonal, NegDiagonal, Columns, solvedboard, n);
            
            if (result != null)
                return result;
            
            solvedboard[r][c] = 0;
            PosDiagonal.put(r-c, false);
            NegDiagonal.put(r+c, false);
            Columns[c] = false;  
        } 
        return null;
    }
}
