import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Board board = new Board();
        char player = 'X';

        while (true) {
            board.print();
            System.out.println("Player " + player + " move (row col):");
            int r = sc.nextInt();
            int c = sc.nextInt();
            if (!board.play(r, c, player)) {
                System.out.println("Invalid move, try again.");
                continue;
            }
            char w = board.checkWinner();
            if (w != '-') {
                board.print();
                System.out.println("Winner: " + w);
                break;
            }
            if (board.isFull()) {
                board.print();
                System.out.println("Draw!");
                break;
            }
            player = (player == 'X') ? 'O' : 'X';
        }
        sc.close();
    }
}
