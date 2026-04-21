import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // ── Shared game state ──────────────────────────────────────────
    static char[][] board = new char[3][3];
    static int currentPlayer;
    static char[] playerSymbol = new char[2];

    // ── UC1: Initialise board ──────────────────────────────────────
    static void initBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // ── UC1: Display board ─────────────────────────────────────────
    static void displayBoard() {
        System.out.println("  Tic-Tac-Toe Board");
        System.out.println("  +" + "---+".repeat(3));
        for (int i = 0; i < 3; i++) {
            System.out.print("  |");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " |");
            }
            System.out.println();
            System.out.println("  +" + "---+".repeat(3));
        }
    }

    // ── UC2: Random toss — assign symbols and starting player ──────
    static void performToss() {
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        if (toss == 0) {
            currentPlayer = 0;       // Player 1 starts
            playerSymbol[0] = 'X';
            playerSymbol[1] = 'O';
        } else {
            currentPlayer = 1;       // Player 2 (computer) starts
            playerSymbol[0] = 'O';
            playerSymbol[1] = 'X';
        }

        System.out.println("Toss result: Player " + (currentPlayer + 1) + " goes first!");
        System.out.println("Player 1 = " + playerSymbol[0] + "  |  Computer = " + playerSymbol[1]);
    }

    // ── UC3: Read slot input from human player ─────────────────────
    static int getPlayerInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        int slot = sc.nextInt();
        return slot;
    }

    // ── UC4: Convert slot (1–9) to row and column indices ──────────
    static int[] getRowCol(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[] { row, col };
    }

    // ── UC5: Validate move — bounds + occupancy ────────────────────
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

    // ── UC6: Place symbol on board ─────────────────────────────────
    static void placeMark(int row, int col, char symbol) {
        board[row][col] = symbol;
        System.out.println("Placed '" + symbol + "' at [" + row + "][" + col + "]");
    }

    // ── UC7: Computer makes a random valid move ────────────────────
    static void computerMove() {
        Random rand = new Random();
        int row, col;

        do {
            int slot = rand.nextInt(9) + 1;   // 1–9
            int[] pos = getRowCol(slot);       // UC4 reused
            row = pos[0];
            col = pos[1];
        } while (!isValidMove(row, col));      // UC5 reused

        placeMark(row, col, playerSymbol[1]);  // UC6 reused
        System.out.println("Computer placed at [" + row + "][" + col + "]");
    }

    // ── Main ───────────────────────────────────────────────────────
    public static void main(String[] args) {
        initBoard();       // UC1
        displayBoard();    // UC1
        performToss();     // UC2

        // Human move (UC3 → UC6)
        int slot = getPlayerInput();           // UC3
        int[] pos = getRowCol(slot);           // UC4
        if (isValidMove(pos[0], pos[1])) {     // UC5
            placeMark(pos[0], pos[1], playerSymbol[currentPlayer]); // UC6
            displayBoard();
        }

        // Computer move (UC7)
        computerMove();
        displayBoard();
    }
}
