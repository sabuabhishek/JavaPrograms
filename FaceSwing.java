import javax.swing.*;
import java.awt.*;

public class FaceSwing extends JFrame {

    int percentage;

    public FaceSwing() {

        setTitle("Student Result Face");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        percentage = Integer.parseInt(
                JOptionPane.showInputDialog("Enter percentage:")
        );

        setVisible(true);
    }

    public void paint(Graphics g) {

        super.paint(g);

        g.drawString("Percentage = " + percentage, 50, 50);

        g.drawOval(100, 100, 150, 150);

        g.fillOval(140, 140, 15, 15);
        g.fillOval(190, 140, 15, 15);

        if (percentage > 50) {
            g.drawArc(140, 170, 70, 40, 180, 180);
        } else {
            g.drawArc(140, 210, 70, 40, 0, 180);
        }
    }

    public static void main(String[] args) {
        new FaceSwing();
    }
}