import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BallGame extends JPanel implements ActionListener {

    private int x = 0, y = 0;        // Ball position
    private int xSpeed = 2, ySpeed = 3; // Ball speed
    private final int BALL_SIZE = 30;   // Ball diameter

    private Timer timer;

    public BallGame() {
        // Timer calls actionPerformed() every 10ms
        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Ball
        g.setColor(Color.RED);
        g.fillOval(x, y, BALL_SIZE, BALL_SIZE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move ball
        x += xSpeed;
        y += ySpeed;

        // Bounce from walls
        if (x < 0 || x > getWidth() - BALL_SIZE) {
            xSpeed = -xSpeed;
        }
        if (y < 0 || y > getHeight() - BALL_SIZE) {
            ySpeed = -ySpeed;
        }

        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bouncing Ball Game");
        BallGame game = new BallGame();

        frame.add(game);
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
