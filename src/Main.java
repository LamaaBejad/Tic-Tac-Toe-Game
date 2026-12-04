import java.util.Scanner;

public class Main {
    static char[][] board = new char[3][3];
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==== Tic Tac Toe Board ====");
        System.out.println("X is you, O is the Bot. Play Now!");
        initBoard();
        displayBoard();
        playerMove();
        displayBoard();
    }

    public static void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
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
        System.out.print("Your turn! Pick a spot (1-9): ");
        int spot = input.nextInt();
        int row = (spot - 1) / 3;
        int col = (spot - 1) % 3;
        board[row][col] = 'X';
    }
}
