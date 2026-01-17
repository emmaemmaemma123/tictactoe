import java.util.Scanner;
public class tictactoe{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] board = new char[3][3];
        boolean playAgain = true;
        while (playAgain) {
            board = playGame(board, scanner);
            System.out.print("Play again? Y/N: ");
            String response = scanner.nextLine();
            char answer = response.charAt(0);

            if (answer == 'Y' || answer == 'y') {
                playAgain = true;
            } else {
                playAgain = false;
            }
        }

        System.out.println("Goodbye!");
    }
    public static char[][] playGame(char[][] board, Scanner scanner) {
        board = resetBoard(board);
        char currentPlayer = 'X';
        int round = 1;
        boolean gameOver = false;

        while (!gameOver) {
            System.out.println("Round "+ ":");
            printBoard(board);

            board = getMove(board, scanner, currentPlayer);

            if (checkWin(board, currentPlayer)) {
                printBoard(board);
                System.out.println("YOU WON!");
                gameOver = true;
            } else if (round == 9) {
                printBoard(board);
                System.out.println("It's a tie!");
                gameOver = true;
            } else {
                if(currentPlayer=='X'){
                    currentPlayer='O';
                } else {
                    currentPlayer='X';
                }
                round++;
            }
        }
        return board;
        }
    public static char[][] getMove(char[][] board, Scanner scanner, char player) {
        boolean validMove = false;

        while (!validMove) {
            System.out.print(player + ", make your move (row,col): ");
            String in = scanner.nextLine();
            if (in.length() == 3 && in.charAt(1) == ',') {
                int row = in.charAt(0) - '0';
                int col = in.charAt(2) - '0';
                if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
                    board[row][col] = player;
                    validMove = true;
                } else {
                    System.out.println("Invalid move. Try again.");
                }

            } else {
                System.out.println("Invalid format. Use row,col");
            }
        }

        return board;
    }
    public static char[][] resetBoard(char[][] board) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = ' ';
            }
        }
        return board;
    }
    public static void printBoard(char[][] board) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print("[" + board[r][c] + "]");
            }
            System.out.println();
        }
    }
    public static boolean checkWin(char[][] board, char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player){
                return true;
            }

            if (board[0][i] == player && board[1][i] == player && board[2][i] == player){
                return true;
            }
        }

        if (board[0][0] == player && board[1][1] == player && board[2][2] == player){
            return true;
        }

        if (board[0][2] == player && board[1][1] == player && board[2][0] == player){
            return true;
        }

        return false;
    }
}