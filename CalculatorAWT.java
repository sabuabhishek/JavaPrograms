import java.awt.*;
import java.awt.event.*;

public class CalculatorAWT extends Frame implements ActionListener {

    Label l1, l2, l3;
    TextField t1, t2, t3;
    Button add, sub, mul, div;

    CalculatorAWT() {

        l1 = new Label("First Number");
        l2 = new Label("Second Number");
        l3 = new Label("Result");

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();

        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");

        setLayout(new GridLayout(5, 2));

        add(l1);
        add(t1);

        add(l2);
        add(t2);

        add(l3);
        add(t3);

        add(add);
        add(sub);
        add(mul);
        add(div);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        setSize(300, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());

        int result = 0;

        if (e.getSource() == add)
            result = a + b;

        if (e.getSource() == sub)
            result = a - b;

        if (e.getSource() == mul)
            result = a * b;

        if (e.getSource() == div)
            result = a / b;

        t3.setText(String.valueOf(result));
    }

    public static void main(String args[]) {
        new CalculatorAWT();
    }
}