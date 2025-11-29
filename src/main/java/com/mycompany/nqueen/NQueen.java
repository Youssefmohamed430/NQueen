/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nqueen;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Dell
 */
public class NQueen {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of N (board size): ");
        int n = sc.nextInt();  
        Board board = new Board(n);
        SolvingNQueenBoard Solver = new SolvingNQueenBoard(board);
        Solver.BackTrackingSolver();
        
//        int[][] board = new int[n][n];
//        Random rand = new Random();
//
//        // وضع الملكات بشكل عشوائي
//        int queens = 0;
//
//        while (queens < n) {
//            int row = rand.nextInt(n);
//            int col = rand.nextInt(n);
//
//            // لو المربع فاضي حط ملكة
//            if (board[row][col] == 0) {
//                board[row][col] = 1;
//                queens++;
//            }
//        }
//
//        // طباعة اللوحة
        printBoard(board.getBoard());
    }

    public static void printBoard(int[][] board) {
        int n = board.length;
        System.out.println("Random Board:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}