
import java.util.Scanner;

public class Player {

    private String name;
    private String choice;

    public Player(String name) {
        this.name = name;
    }

    public void makeChoice(Scanner sc) {

        System.out.println("\nChoose your move:");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissor");

        System.out.print("Enter your choice: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            sc.next();
            choice = null;
            return;
        }

        int option = sc.nextInt();

        switch (option) {
            case 1:
                choice = "Rock";
                break;
            case 2:
                choice = "Paper";
                break;
            case 3:
                choice = "Scissor";
                break;
            default:
                System.out.println("Invalid choice! Select 1, 2, or 3.");
                choice = null;
        }
    }

    public String getName() {
        return name;
    }

    public String getChoice() {
        return choice;
    }
}
