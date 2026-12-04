
import java.util.Random;

public class Computer {

    private String choice;
    private Random random;

    public Computer() {
        random = new Random();
    }

    public void makeChoice(String mostFrequentChoice, String difficulty) {

        // EASY: Completely random
        if (difficulty.equals("Easy") || mostFrequentChoice == null) {
            choice = randomChoice();
            return;
        }

        int probability;

        if (difficulty.equals("Medium")) {
            probability = 60;
        } else {
            probability = 85;
        }

        // Decide whether to use adaptive strategy
        int chance = random.nextInt(100);

        if (chance < probability) {
            choice = counterMove(mostFrequentChoice);
        } else {
            choice = randomChoice();
        }
    }

    private String randomChoice() {

        String[] choices = {"Rock", "Paper", "Scissor"};

        return choices[random.nextInt(3)];
    }

    private String counterMove(String playerChoice) {

        switch (playerChoice) {

            case "Rock":
                return "Paper";

            case "Paper":
                return "Scissor";

            case "Scissor":
                return "Rock";

            default:
                return randomChoice();
        }
    }

    public String getChoice() {
        return choice;
    }
}
