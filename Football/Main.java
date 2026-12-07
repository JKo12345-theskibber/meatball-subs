import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        Team eagles = new Team("Eagles");
        Team cowboys = new Team("Cowboys");
        GameState game = new GameState(eagles, cowboys);

        System.out.println("Welcome to Football Simulator! You coach the Eagles.");
        System.out.println();

        while (!game.isGameOver()) {
            game.printStatus();
            int choice;

            if (game.getPossession() == eagles) {
                System.out.println("1) Run  2) Short pass  3) Deep pass  4) Field goal  5) Punt");
                System.out.print("Your play: ");
                choice = scanner.nextInt();
                while (choice < 1 || choice > 5) {
                    System.out.print("Enter a number from 1 to 5: ");
                    choice = scanner.nextInt();
                }
            } else {
                choice = game.chooseComputerPlay(random);
                System.out.println("Cowboys go for " + game.playName(choice) + ".");
            }

            game.runPlay(choice, random);
            System.out.println();
        }

        game.printFinalScore();
    }
}
