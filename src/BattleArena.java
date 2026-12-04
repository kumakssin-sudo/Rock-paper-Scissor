
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class BattleArena extends JPanel {

    private String playerMove = "?";
    private String computerMove = "?";
    private String result = "CHOOSE YOUR MOVE";

    private final Color background = new Color(15, 18, 32);
    private final Color blue = new Color(35, 175, 255);
    private final Color purple = new Color(165, 85, 255);

    public BattleArena() {

        setPreferredSize(new Dimension(850, 400));
        setBackground(background);
        setOpaque(true);
    }

    public void setMoves(String player, String computer) {

        playerMove = player;
        computerMove = computer;

        repaint();
    }

    public void setResult(String result) {

        this.result = result;

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setRenderingHint(
                RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);

        int width = getWidth();
        int height = getHeight();

        drawBackground(g2, width, height);

        drawPlayerZone(g2, width, height);

        drawComputerZone(g2, width, height);

        drawVersus(g2, width, height);

        drawResult(g2, width, height);

        g2.dispose();
    }

    // BACKGROUND
    private void drawBackground(Graphics2D g, int w, int h) {

        GradientPaint gradient = new GradientPaint(
                0, 0, new Color(18, 23, 45),
                w, h, new Color(10, 12, 25));

        g.setPaint(gradient);
        g.fillRect(0, 0, w, h);

        // Arena floor
        g.setColor(new Color(35, 45, 75));

        g.drawLine(0, h - 65, w, h - 65);

        g.setColor(new Color(25, 35, 60));

        for (int i = 0; i < w; i += 50) {
            g.drawLine(w / 2, h - 65, i, h);
        }

        // Centre glow
        RadialGradientPaint glow = new RadialGradientPaint(
                new Point2D.Float(w / 2f, h / 2f),
                Math.max(w, h) / 2f,
                new float[] { 0f, 1f },
                new Color[] {
                        new Color(75, 65, 160, 55),
                        new Color(10, 12, 25, 0)
                });

        g.setPaint(glow);
        g.fillRect(0, 0, w, h);
    }

    // PLAYER ZONE
    private void drawPlayerZone(Graphics2D g, int w, int h) {

        int cardWidth = Math.min(450, w / 2 - 70);
        int cardHeight = Math.min(300, h - 140);

        int x = (w / 2 - cardWidth) / 2;
        int y = (h - cardHeight) / 2 - 10;

        drawCard(g, x, y, cardWidth, cardHeight, blue);

        drawText(g, "PLAYER", x + 25, y + 42, blue, 22);

        drawMove(
                g, playerMove,
                x + cardWidth / 2,
                y + cardHeight / 2 + 10,
                blue);
    }

    // COMPUTER ZONE
    private void drawComputerZone(Graphics2D g, int w, int h) {

        int cardWidth = Math.min(450, w / 2 - 70);
        int cardHeight = Math.min(300, h - 140);

        int x = w / 2 + (w / 2 - cardWidth) / 2;
        int y = (h - cardHeight) / 2 - 10;

        drawCard(g, x, y, cardWidth, cardHeight, purple);

        drawText(g, "COMPUTER", x + 25, y + 42, purple, 22);

        drawMove(
                g, computerMove,
                x + cardWidth / 2,
                y + cardHeight / 2 + 10,
                purple);
    }

    // PANEL
    private void drawCard(
            Graphics2D g,
            int x, int y,
            int w, int h,
            Color accent) {

        g.setColor(new Color(25, 30, 55, 230));

        g.fillRoundRect(x, y, w, h, 25, 25);

        g.setColor(accent);

        g.setStroke(new BasicStroke(2));

        g.drawRoundRect(x, y, w, h, 25, 25);
    }

    // MOVE DRAWING
    private void drawMove(
            Graphics2D g,
            String move,
            int x, int y,
            Color accent) {

        Graphics2D shape = (Graphics2D) g.create();

        shape.translate(x, y);

        switch (move) {

            case "Rock":
                drawRock(shape, accent);
                break;

            case "Paper":
                drawPaper(shape, accent);
                break;

            case "Scissor":
            case "Scissors":
                drawScissors(shape, accent);
                break;

            default:
                drawQuestionMark(shape, accent);
        }

        shape.dispose();
    }

    // ROCK VECTOR
    private void drawRock(Graphics2D g, Color accent) {

        Path2D rock = new Path2D.Double();

        rock.moveTo(-65, 25);
        rock.lineTo(-45, -35);
        rock.lineTo(-5, -65);
        rock.lineTo(45, -40);
        rock.lineTo(65, 15);
        rock.lineTo(35, 55);
        rock.lineTo(-35, 55);
        rock.closePath();

        GradientPaint gradient = new GradientPaint(
                -50, -60, new Color(190, 205, 225),
                50, 60, new Color(65, 75, 100));

        g.setPaint(gradient);
        g.fill(rock);

        g.setColor(new Color(230, 240, 255));

        g.setStroke(new BasicStroke(2));

        g.draw(rock);

        g.setColor(new Color(80, 95, 125));

        g.drawLine(-45, -25, -5, -5);
        g.drawLine(-5, -5, 45, -35);
        g.drawLine(-5, -5, 5, 40);
    }

    // PAPER VECTOR
    private void drawPaper(Graphics2D g, Color accent) {

        Path2D paper = new Path2D.Double();

        paper.moveTo(-45, -60);
        paper.lineTo(25, -60);
        paper.lineTo(55, -30);
        paper.lineTo(55, 60);
        paper.lineTo(-45, 60);
        paper.closePath();

        g.setPaint(new GradientPaint(
                -45, -60, Color.WHITE,
                55, 60, new Color(180, 195, 225)));

        g.fill(paper);

        g.setColor(accent);
        g.setStroke(new BasicStroke(2));

        g.draw(paper);

        // Folded corner
        Path2D fold = new Path2D.Double();

        fold.moveTo(25, -60);
        fold.lineTo(25, -30);
        fold.lineTo(55, -30);

        fold.closePath();

        g.setColor(new Color(150, 165, 195));
        g.fill(fold);

        g.setColor(new Color(110, 125, 155));
        g.draw(fold);

        // Paper lines
        g.setColor(new Color(125, 145, 180));

        for (int i = -5; i <= 30; i += 15) {
            g.drawLine(-25, i, 30, i);
        }
    }

    // SCISSORS VECTOR
    private void drawScissors(Graphics2D g, Color accent) {

        // Blades
        g.setStroke(new BasicStroke(
                9, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));

        g.setPaint(new GradientPaint(
                -50, -50, Color.WHITE,
                50, 50, new Color(115, 135, 175)));

        g.drawLine(0, 0, -60, -55);
        g.drawLine(0, 0, -60, 55);

        // Handles
        g.setStroke(new BasicStroke(7));

        g.setColor(accent);

        g.drawOval(15, -55, 45, 45);
        g.drawOval(15, 10, 45, 45);

        // Centre joint
        g.setColor(new Color(220, 230, 255));
        g.fillOval(-8, -8, 16, 16);

        g.setColor(accent);
        g.drawOval(-8, -8, 16, 16);
    }

    // UNKNOWN MOVE
    private void drawQuestionMark(Graphics2D g, Color accent) {

        drawText(g, "?", -10, 20, accent, 75);
    }

    // VS
    private void drawVersus(Graphics2D g, int w, int h) {

        drawText(
                g, "VS",
                w / 2 - 20,
                h / 2 + 10,
                new Color(255, 195, 75),
                30);
    }

    // RESULT
    private void drawResult(Graphics2D g, int w, int h) {

        int bannerWidth = Math.min(380, w - 40);
        int bannerHeight = 48;

        int x = (w - bannerWidth) / 2;
        int y = h - 65;

        g.setColor(new Color(10, 12, 25, 240));

        g.fillRoundRect(
                x, y, bannerWidth, bannerHeight, 22, 22);

        g.setColor(new Color(65, 110, 220));

        g.setStroke(new BasicStroke(2));

        g.drawRoundRect(
                x, y, bannerWidth, bannerHeight, 22, 22);

        FontMetrics fm = g.getFontMetrics(
                new Font("Arial", Font.BOLD, 15));

        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.setColor(Color.WHITE);

        int textX = x + (bannerWidth - fm.stringWidth(result)) / 2;
        int textY = y + (bannerHeight + fm.getAscent()) / 2 - 3;

        g.drawString(result, textX, textY);
    }

    // TEXT HELPER
    private void drawText(
            Graphics2D g,
            String text,
            int x, int y,
            Color color,
            int size) {

        g.setFont(new Font(
                "Arial",
                Font.BOLD,
                size));

        g.setColor(color);

        g.drawString(text, x, y);
    }
}
