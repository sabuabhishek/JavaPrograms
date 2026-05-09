import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HouseSwing extends JFrame implements MouseListener {

    Color doorColor = Color.red;

    public HouseSwing() {

        setTitle("House Drawing");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        addMouseListener(this);

        setVisible(true);
    }

    public void paint(Graphics g) {

        super.paint(g);

        g.drawRect(150, 150, 200, 200);

        int x[] = {150, 250, 350};
        int y[] = {150, 70, 150};

        g.drawPolygon(x, y, 3);

        g.setColor(doorColor);
        g.fillRect(220, 250, 50, 100);
    }

    public void mouseClicked(MouseEvent e) {
        doorColor = Color.red;
        repaint();
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new HouseSwing();
    }
}