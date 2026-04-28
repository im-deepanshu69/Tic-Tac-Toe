// ============================================================
// UC10: Detect Draw Condition
// Goal    : Detect when board is full and no winner exists
// Concepts: Counting Logic, Loop Traversal, Boolean Flags
// ============================================================

import java.util.Random;
import java.util.Scanner;

public class UC10_CheckDraw {

    static char[][] board        = new char[3][3];
    static int      currentPlayer;
    static char[]   playerSymbol  = new char[2];
    static boolean  isHumanTurn   = true;
    static boolean  gameOver      = false;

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
        isHumanTurn = (currentPlayer == 0);
        System.out.println("Toss result: Player " + (currentPlayer + 1) + " goes first!");
        System.out.println("Player 1 = " + playerSymbol[0] + "  |  Computer = " + playerSymbol[1]);
    }

    static int getPlayerInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    static int[] getRowCol(int slot) {
        return new int[] { (slot - 1) / 3, (slot - 1) % 3 };
    }

    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move: out of bounds.");
            return false;
        }
        if (board[row][col] != '-') {
            System.out.println("Invalid move: cell already taken.");
            return false;
        }
        return true;
    }

    static void placeMark(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    static void computerMove() {
        Random rand = new Random();
        int row, col;
        do {
            int slot  = rand.nextInt(9) + 1;
            int[] pos = getRowCol(slot);
            row = pos[0];
            col = pos[1];
        } while (!isValidMove(row, col));
        placeMark(row, col, playerSymbol[1]);
        System.out.println("Computer placed at [" + row + "][" + col + "]");
    }

    static boolean hasWon(char symbol) {
        for (int i = 0; i < 3; i++)
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;
        for (int j = 0; j < 3; j++)
            if (board[0][j] == symbol && board[1][j] == symbol && board[2][j] == symbol)
                return true;
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;
        return false;
    }

    // UC10: Traverse board — if any cell is '-' it is not a draw
    static boolean isDraw() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == '-')
                    return false;
        return true;
    }

    static void gameLoop() {
        while (!gameOver) {
            displayBoard();

            if (isHumanTurn) {
                System.out.println("--- Player 1's turn (" + playerSymbol[0] + ") ---");
                int slot; int[] pos;
                do { slot = getPlayerInput(); pos = getRowCol(slot); }
                while (!isValidMove(pos[0], pos[1]));
                placeMark(pos[0], pos[1], playerSymbol[0]);

                if (hasWon(playerSymbol[0])) {
                    displayBoard(); System.out.println("Player 1 wins!"); gameOver = true; continue;
                }
            } else {
                System.out.println("--- Computer's turn (" + playerSymbol[1] + ") ---");
                computerMove();

                if (hasWon(playerSymbol[1])) {
                    displayBoard(); System.out.println("Computer wins!"); gameOver = true; continue;
                }
            }

            // UC10: Draw check after every move
            if (isDraw()) {
                displayBoard();
                System.out.println("It's a draw!");
                gameOver = true;
            }

            isHumanTurn = !isHumanTurn;
        }
    }

    public static void main(String[] args) {
        initBoard();
        performToss();
        gameLoop();
    }
}