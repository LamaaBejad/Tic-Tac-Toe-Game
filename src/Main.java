import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

public class Main {
    static char[][] board = new char[3][3];
    static Scanner input = new Scanner(System.in);
    static Random random = new Random();
    static int playerScore = 0;
    static int botScore = 0;

    public static void main(String[] args) {
        System.out.println("==== Tic Tac Toe Board ====");
        System.out.println("X is you, O is the Bot. Play Now!");

        int rounds = 0;
        while (rounds == 0) {
            try {
                System.out.print("Choose mode: 1. One round  2. Best of 3 : ");
                int choice = input.nextInt();
                if (choice == 1) {
                    rounds = 1;
                } else if (choice == 2) {
                    rounds = 3;
                } else {
                    System.out.println("Please choose 1 or 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number!");
                input.next();
            }
        }

        try {
            for (int r = 1; r <= rounds; r++) {
                System.out.println("===== Round " + r + " =====");
                playRound();
                System.out.println("Score -> You: " + playerScore + " | Bot: " + botScore);
            }

            if (rounds == 3) {
                if (playerScore > botScore) {
                    System.out.println("You are the champion! ");
                } else if (botScore > playerScore) {
                    System.out.println("Bot is the champion! Better luck next time.");
                } else {
                    System.out.println("It's a tie overall!");
                }
            }
        } finally {
            System.out.println("Thanks for playing!");
            input.close();
        }
    }

    public static void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = (char) ('1' + i * 3 + j);
            }
        }
    }

    public static void displayBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < board[i].length - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < board.length - 1) {
                System.out.println("---*---*---");
            }
        }
    }

    public static void playerMove() {
        while (true) {
            try {

                System.out.print("Your turn! Pick a spot (1-9): ");
                int spot = input.nextInt();
                checkSpot(spot);
                int row = (spot - 1) / 3;
                int col = (spot - 1) % 3;
                board[row][col] = 'X';
                break;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number!");
                input.next();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Something went wrong, try again.");
            }

        }
    }

    public static void checkSpot(int spot) throws IllegalArgumentException {
        if (spot < 1 || spot > 9) {
            throw new IllegalArgumentException("Invalid spot! Please pick a number from 1 to 9.");
        }
        int row = (spot - 1) / 3;
        int col = (spot - 1) % 3;
        if (board[row][col] == 'X' || board[row][col] == '0') {
            throw new IllegalArgumentException("That spot is taken! Pick another one.");
        }
    }

    public static void botMove() {
        while (true) {
            int spot = random.nextInt(9) + 1;
            int row = (spot - 1) / 3;
            int col = (spot - 1) % 3;
            if (board[row][col] != 'X' && board[row][col] != 'O') {
                board[row][col] = 'O';
                System.out.println("Bot picked spot " + spot);
                break;
            }
        }
    }

    public static boolean checkWinner(char p) {
        for (int i = 0; i < 3; i++) {
            // للصف
            if (board[i][0] == p && board[i][1] == p && board[i][2] == p) {
                return true;
            } // للعمود
            if (board[0][i] == p && board[1][i] == p && board[2][i] == p) {
                return true;
            }
        } // للقطرين
        if (board[0][0] == p && board[1][1] == p && board[2][2] == p) {
            return true;
        }
        if (board[0][2] == p && board[1][1] == p && board[2][0] == p) {
            return true;
        }
        return false;
    }

    public static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'X' && board[i][j] != 'O') {
                    return false;
                }
            }
        }
        return true;
    }
    public static void playRound() {
        initBoard();
        displayBoard();
        while (true) {
            playerMove();
            displayBoard();
            if (checkWinner('X')) {
                System.out.println("You win this round!");
                playerScore++;
                break;
            }
            if (isBoardFull()) {
                System.out.println("It's a draw!");
                break;
            }
            botMove();
            displayBoard();
            if (checkWinner('O')) {
                System.out.println("Bot wins this round!");
                botScore++;
                break;
            }
            if (isBoardFull()) {
                System.out.println("It's a draw!");
                break;
            }
        }
    }
}
