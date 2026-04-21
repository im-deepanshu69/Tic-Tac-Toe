// ============================================================
// UC2: Random Toss and Symbol Assignment
// Goal    : Randomly decide which player starts and assign X/O
// Concepts: Random Number Generation, Conditional Logic,
//           Game State Variables
// ============================================================

import java.util.Random;

public class UC2_PerformToss {

    static char[][] board = new char[3][3];
    static int currentPlayer;
    static char[] playerSymbol = new char[2];

    static void initBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    static void displayBoard() {
        System.out.println("  Tic-Tac-Toe Board");
        System.out.println("  +" + "---+".repeat(3));
        for (int i = 0; i < 3; i++) {
            System.out.print("  |");
            for (int j = 0; j < 3; j++)
                System.out.print(" " + board[i][j] + " |");
            System.out.println();
            System.out.println("  +" + "---+".repeat(3));
        }
    }

    static void performToss() {
        Random rand = new Random();
        int toss = rand.nextInt(2);
        if (toss == 0) { currentPlayer = 0; playerSymbol[0] = 'X'; playerSymbol[1] = 'O'; }
        else           { currentPlayer = 1; playerSymbol[0] = 'O'; playerSymbol[1] = 'X'; }
        System.out.println("Toss result: Player " + (currentPlayer + 1) + " goes first!");
        System.out.println("Player 1 = " + playerSymbol[0] + "  |  Computer = " + playerSymbol[1]);
    }

    public static void main(String[] args) {
        initBoard();
        displayBoard();
        performToss();
    }
}
