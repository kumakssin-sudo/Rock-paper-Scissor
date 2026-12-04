
import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {

    private Game game;
    private BattleArena arena;

    private JLabel playerScoreLabel;
    private JLabel computerScoreLabel;
    private JLabel drawsLabel;
    private JLabel statusLabel;

    private JButton rockButton;
    private JButton paperButton;
    private JButton scissorButton;

    private JComboBox<String> modeBox;
    private JComboBox<String> difficultyBox;

    private final Color BACKGROUND = new Color(12, 15, 28);
    private final Color PANEL = new Color(25, 30, 50);
    private final Color WHITE = Color.WHITE;

    public GameWindow() {

        game = new Game();

        setTitle("Rock Paper Scissors - Arcade");
        setSize(1050, 800);
        setMinimumSize(new Dimension(850, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        // HEADER
        JLabel title = new JLabel(
            "ROCK PAPER SCISSORS",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "THE ULTIMATE ARCADE BATTLE",
            SwingConstants.CENTER
        );

        subtitle.setFont(new Font("Arial", Font.BOLD, 13));
        subtitle.setForeground(new Color(40, 190, 255));

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setOpaque(false);

        header.add(title);
        header.add(subtitle);

        // SETTINGS
        JPanel settings = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 25, 10)
        );

        settings.setBackground(PANEL);

        JLabel modeLabel = new JLabel("GAME MODE");
        modeLabel.setForeground(WHITE);

        modeBox = new JComboBox<>(
            new String[]{"Normal", "Best of 5"}
        );

        JLabel difficultyLabel = new JLabel("DIFFICULTY");
        difficultyLabel.setForeground(WHITE);

        difficultyBox = new JComboBox<>(
            new String[]{"Easy", "Medium", "Hard"}
        );

        settings.add(modeLabel);
        settings.add(modeBox);
        settings.add(difficultyLabel);
        settings.add(difficultyBox);

        JPanel topPanel = new JPanel(new BorderLayout(5, 12));
        topPanel.setOpaque(false);

        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(settings, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // BATTLE ARENA
        arena = new BattleArena();

        JPanel arenaContainer = new JPanel(new GridBagLayout());
        arenaContainer.setOpaque(false);

        arenaContainer.add(arena);

        mainPanel.add(arenaContainer, BorderLayout.CENTER);

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout(12, 12));
        bottomPanel.setOpaque(false);

        // MOVE BUTTONS
        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 3, 15, 10)
        );

        buttonPanel.setOpaque(false);

        rockButton = createButton(
            "ROCK", new Color(35, 150, 255)
        );

        paperButton = createButton(
            "PAPER", new Color(145, 85, 255)
        );

        scissorButton = createButton(
            "SCISSOR", new Color(255, 85, 120)
        );

        rockButton.addActionListener(e -> playRound("Rock"));
        paperButton.addActionListener(e -> playRound("Paper"));
        scissorButton.addActionListener(e -> playRound("Scissor"));

        buttonPanel.add(rockButton);
        buttonPanel.add(paperButton);
        buttonPanel.add(scissorButton);

        // SCOREBOARD
        JPanel scoreboard = new JPanel(
            new GridLayout(1, 3, 12, 5)
        );

        scoreboard.setOpaque(false);

        playerScoreLabel = createScoreLabel("PLAYER: 0");
        computerScoreLabel = createScoreLabel("COMPUTER: 0");
        drawsLabel = createScoreLabel("DRAWS: 0");

        scoreboard.add(playerScoreLabel);
        scoreboard.add(computerScoreLabel);
        scoreboard.add(drawsLabel);

        // STATUS AND RESET
        JPanel controlPanel = new JPanel(
            new BorderLayout(15, 5)
        );

        controlPanel.setOpaque(false);

        statusLabel = new JLabel(
            "CHOOSE YOUR MOVE",
            SwingConstants.CENTER
        );

        statusLabel.setFont(new Font("Arial", Font.BOLD, 17));
        statusLabel.setForeground(new Color(40, 190, 255));

        JButton resetButton = createButton(
            "NEW GAME",
            new Color(90, 75, 180)
        );

        resetButton.addActionListener(e -> resetGame());

        controlPanel.add(statusLabel, BorderLayout.CENTER);
        controlPanel.add(resetButton, BorderLayout.EAST);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(scoreboard, BorderLayout.CENTER);
        bottomPanel.add(controlPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // SETTINGS ACTIONS
        difficultyBox.addActionListener(e -> {

            game.setDifficulty(
                (String) difficultyBox.getSelectedItem()
            );

            statusLabel.setText(
                "DIFFICULTY: " + difficultyBox.getSelectedItem()
            );
        });

        modeBox.addActionListener(e -> resetGame());

        game.setDifficulty("Easy");

        add(mainPanel);

        setVisible(true);
    }

    // PLAY ROUND
    private void playRound(String playerChoice) {

        if (isBestOfFive() && game.isMatchOver()) {
            return;
        }

        String outcome = game.playRound(playerChoice);

        String computerChoice = game.getComputerChoice();

        // Update battle arena
        arena.setMoves(playerChoice, computerChoice);

        // Display round result
        if (outcome.equals("PLAYER")) {

            arena.setResult("PLAYER WINS!");

            statusLabel.setForeground(
                new Color(40, 220, 180)
            );

            statusLabel.setText("YOU WON THIS ROUND!");

        }
        else if (outcome.equals("COMPUTER")) {

            arena.setResult("COMPUTER WINS!");

            statusLabel.setForeground(
                new Color(255, 100, 120)
            );

            statusLabel.setText("COMPUTER WON THIS ROUND!");

        }
        else {

            arena.setResult("IT'S A DRAW!");

            statusLabel.setForeground(
                new Color(255, 200, 80)
            );

            statusLabel.setText("IT'S A DRAW!");
        }

        updateScoreboard();

        if (isBestOfFive()) {
            updateMatchStatus();
        }
    }

    // GAME MODE
    private boolean isBestOfFive() {

        return "Best of 5".equals(
            modeBox.getSelectedItem()
        );
    }

    // MATCH STATUS
    private void updateMatchStatus() {

        if (game.isMatchOver()) {

            if (game.getMatchWinner().equals("PLAYER")) {

                statusLabel.setText("YOU WON THE MATCH!");

                statusLabel.setForeground(
                    new Color(40, 220, 180)
                );

                arena.setResult("MATCH VICTORY!");

            }
            else {

                statusLabel.setText("COMPUTER WON THE MATCH!");

                statusLabel.setForeground(
                    new Color(255, 100, 120)
                );

                arena.setResult("MATCH DEFEAT!");
            }

            setButtonsEnabled(false);
        }
        else {

            statusLabel.setForeground(WHITE);

            statusLabel.setText(
                "BEST OF 5 | PLAYER: "
                + game.getPlayerScore()
                + " - COMPUTER: "
                + game.getComputerScore()
            );
        }
    }

    // SCOREBOARD
    private void updateScoreboard() {

        playerScoreLabel.setText(
            "PLAYER: " + game.getPlayerScore()
        );

        computerScoreLabel.setText(
            "COMPUTER: " + game.getComputerScore()
        );

        drawsLabel.setText(
            "DRAWS: " + game.getDraws()
        );
    }

    // RESET GAME
    private void resetGame() {

        game.resetScores();

        game.setDifficulty(
            (String) difficultyBox.getSelectedItem()
        );

        // Return arena to initial state
        arena.setMoves("?", "?");
        arena.setResult("CHOOSE YOUR MOVE");

        statusLabel.setText("NEW MATCH READY");

        statusLabel.setForeground(
            new Color(40, 190, 255)
        );

        updateScoreboard();

        setButtonsEnabled(true);
    }

    // ENABLE / DISABLE BUTTONS
    private void setButtonsEnabled(boolean enabled) {

        rockButton.setEnabled(enabled);
        paperButton.setEnabled(enabled);
        scissorButton.setEnabled(enabled);
    }

    // BUTTON DESIGN
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        button.setForeground(WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setOpaque(true);

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {

                if (button.isEnabled()) {
                    button.setBackground(color.brighter());
                }
            }

            public void mouseExited(java.awt.event.MouseEvent e) {

                button.setBackground(color);
            }
        });

        return button;
    }

    // SCORE LABEL
    private JLabel createScoreLabel(String text) {

        JLabel label = new JLabel(
            text,
            SwingConstants.CENTER
        );

        label.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        label.setForeground(WHITE);
        label.setOpaque(true);
        label.setBackground(PANEL);

        label.setBorder(
            BorderFactory.createEmptyBorder(15, 5, 15, 5)
        );

        return label;
    }
}
