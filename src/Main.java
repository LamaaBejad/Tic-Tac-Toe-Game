import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

public class Main {
    static char[][] board = new char[3][3];
    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("==== Tic Tac Toe Board ====");
        System.out.println("X is you, O is the Bot. Play Now!");
        initBoard();
        displayBoard();
        playerMove();
        displayBoard();
        botMove();
        displayBoard();
    }

    public static void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = (char) ('1' + i * 3 +j);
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
}
