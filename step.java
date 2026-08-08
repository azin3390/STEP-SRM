import java.util.Random;
import java.util.Scanner;

public class step {

    public static String playRound(String player, String computer) {

        if (player.equals(computer))
            return "Draw";

        if ((player.equals("Rock") && computer.equals("Scissors")) ||
            (player.equals("Paper") && computer.equals("Rock")) ||
            (player.equals("Scissors") && computer.equals("Paper")))
            return "Player Wins";

        return "Computer Wins";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        String[] moves = {"Rock", "Paper", "Scissors"};

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter move: ");
            String player = sc.nextLine();

            String computer = moves[r.nextInt(3)];

            System.out.println(playRound(player, computer));
        }
    }
}