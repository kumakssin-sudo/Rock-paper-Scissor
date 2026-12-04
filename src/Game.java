
import java.util.HashMap;
import java.util.Map;

public class Game {

    private Computer computer;

    private int playerScore;
    private int computerScore;
    private int draws;

    private String difficulty;

    private Map<String, Integer> playerHistory;

    public Game() {

        computer = new Computer();

        playerHistory = new HashMap<>();

        difficulty = "Easy";

        resetScores();
    }

    public String playRound(String playerChoice) {

        // Check if best-of-5 match is already over
        if (isMatchOver()) {
            return "MATCH_OVER";
        }

        // Get the player's most frequent previous move
        String prediction = getMostFrequentChoice();

        // Generate computer choice
        computer.makeChoice(prediction, difficulty);

        String computerChoice = computer.getChoice();

        // Record current player choice for future predictions
        playerHistory.put(
            playerChoice,
            playerHistory.getOrDefault(playerChoice, 0) + 1
        );

        // Determine winner
        if (playerChoice.equalsIgnoreCase(computerChoice)) {

            draws++;
            return "DRAW";

        } else if (

            (playerChoice.equalsIgnoreCase("Rock") &&
                computerChoice.equals("Scissor")) ||

            (playerChoice.equalsIgnoreCase("Paper") &&
                computerChoice.equals("Rock")) ||

            (playerChoice.equalsIgnoreCase("Scissor") &&
                computerChoice.equals("Paper"))

        ) {

            playerScore++;
            return "PLAYER";

        } else {

            computerScore++;
            return "COMPUTER";
        }
    }

    private String getMostFrequentChoice() {

        if (playerHistory.isEmpty()) {
            return null;
        }

        String mostFrequent = null;
        int highestCount = 0;

        for (String move : playerHistory.keySet()) {

            int count = playerHistory.get(move);

            if (count > highestCount) {
                highestCount = count;
                mostFrequent = move;
            }
        }

        return mostFrequent;
    }

    public String getComputerChoice() {
        return computer.getChoice();
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public int getComputerScore() {
        return computerScore;
    }

    public int getDraws() {
        return draws;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getDifficulty() {
        return difficulty;
    }

    // Best-of-5: First to 3 wins
    public boolean isMatchOver() {

        return playerScore >= 3 || computerScore >= 3;
    }

    public String getMatchWinner() {

        if (playerScore >= 3) {
            return "PLAYER";
        }

        if (computerScore >= 3) {
            return "COMPUTER";
        }

        return "ONGOING";
    }

    public void resetScores() {

        playerScore = 0;
        computerScore = 0;
        draws = 0;

        if (playerHistory != null) {
            playerHistory.clear();
        }
    }
}
