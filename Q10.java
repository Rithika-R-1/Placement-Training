
import java.util.Scanner;

class Q10{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] board = {'1','2','3','4','5','6','7','8','9'};
        char player = 'X';
        int moves = 0;

        while (moves < 9) {
            System.out.println();

            for (int i = 0; i < 9; i++) {
                System.out.print(board[i] + " ");

                if (i % 3 == 2) {
                    System.out.println();
                }
            }

            System.out.println("Player " + player + ", enter position:");
            int pos = sc.nextInt();

            switch (pos) {
                case 1: case 2: case 3:
                case 4: case 5: case 6:
                case 7: case 8: case 9:
                    if (board[pos - 1] >= '1' &&
                        board[pos - 1] <= '9') {
                        board[pos - 1] = player;
                    } else {
                        System.out.println("Position already filled!");
                        continue;
                    }
                    break;

                default:
                    System.out.println("Invalid position!");
                    continue;
            }

            moves++;

            if ((board[0] == player && board[1] == player && board[2] == player) ||
                (board[3] == player && board[4] == player && board[5] == player) ||
                (board[6] == player && board[7] == player && board[8] == player) ||
                (board[0] == player && board[3] == player && board[6] == player) ||
                (board[1] == player && board[4] == player && board[7] == player) ||
                (board[2] == player && board[5] == player && board[8] == player) ||
                (board[0] == player && board[4] == player && board[8] == player) ||
                (board[2] == player && board[4] == player && board[6] == player)) {

                System.out.println("Player " + player + " Wins!");
                return;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        System.out.println("Match Draw!");

        for (int i = 0; i < 9; i++) {
            System.out.print(board[i] + " ");
            if (i % 3 == 2) {
                System.out.println();
            }
        }
    }
}
