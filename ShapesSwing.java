import javax.swing.*;
import java.awt.*;

public class ShapesSwing extends JFrame {

    public ShapesSwing() {
        setTitle("Shapes Drawing");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void paint(Graphics g) {

        super.paint(g);

        g.drawLine(50, 50, 200, 50);

        g.drawRect(50, 100, 150, 80);

        g.drawOval(50, 220, 100, 100);
    }

    public static void main(String[] args) {
        new ShapesSwing();
    }
}