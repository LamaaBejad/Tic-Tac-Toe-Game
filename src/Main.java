public class Main {
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initBoard();
    }

    public static void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }
}
