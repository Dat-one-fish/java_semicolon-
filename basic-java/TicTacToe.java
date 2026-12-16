import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };

        int turn = 0;
        char player = 'X';
        char lastPlayer = 'O';

        while (true) {
            for (int row = 0; row < 3; row++) {
                System.out.println(" " + board[row][0] + " | " + board[row][1] + " | " + board[row][2]);
                if (row < 2) {
                    System.out.println("---+---+---");
                }
            }
            System.out.println();

            boolean won = false;
            for (int i = 0; i < 3; i++) {
                if (board[i][0] == lastPlayer && board[i][1] == lastPlayer && board[i][2] == lastPlayer) {
                    won = true;
                }
                if (board[0][i] == lastPlayer && board[1][i] == lastPlayer && board[2][i] == lastPlayer) {
                    won = true;
                }
            }
            if (board[0][0] == lastPlayer && board[1][1] == lastPlayer && board[2][2] == lastPlayer) {
                won = true;
            }
            if (board[0][2] == lastPlayer && board[1][1] == lastPlayer && board[2][0] == lastPlayer) {
                won = true;
            }

            if (won) {
                System.out.println("Player " + lastPlayer + " wins!");
                break;
            }
            if (turn == 9) {
                System.out.println("It's a draw!");
                break;
            }

            int row = 0;
            int column = 0;
            boolean validMove = false;
            while (!validMove) {
                System.out.print("Player " + player + ", select a position (1-9): ");
                int position = input.nextInt();

                if (position < 1 || position > 9) {
                    System.out.println("Invalid position.");
                } else {
                    row = (position - 1) / 3;
                    column = (position - 1) % 3;
                    if (board[row][column] == 'X' || board[row][column] == 'O') {
                        System.out.println("That position is taken.");
                    } else {
                        validMove = true;
                    }
                }
            }

            board[row][column] = player;
            turn++;
            lastPlayer = player;
            if (player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }
        }
    }
}
