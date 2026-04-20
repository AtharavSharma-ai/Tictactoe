package org.example;

public class Tictactoe {
    public static void main(String[] args) {
        // Create a 3x3 character array
        char[][] board = new char[3][3];

        // Initialize all cells with '-'
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '-';
            }
        }

        // Print the board
        System.out.println("Empty Tic-Tac-Toe Board:");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println(); // Move to next line after each row
        }
    }
}
