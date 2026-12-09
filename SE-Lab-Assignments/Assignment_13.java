/*Problem statement:-
  
Design a basic calculator using Java AWT that performs arithmetic operations
such as addition, subtraction, multiplication, and division. Use TextField, 
Button, and Label components, and arrange them neatly using FlowLayout.  */

import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {

    Label l1, l2, l3;
    TextField t1, t2, t3;
    Button b1, b2, b3, b4, b5;

    Calculator() {
        setTitle("Calculator");
        setLayout(new GridLayout(5, 2));

        l1 = new Label("First Number:");
        t1 = new TextField();

        l2 = new Label("Second Number:");
        t2 = new TextField();

        l3 = new Label("Result:");
        t3 = new TextField();
        t3.setEditable(false);

        b1 = new Button("+");
        b2 = new Button("-");
        b3 = new Button("*");
        b4 = new Button("/");
        b5 = new Button("Clear");

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);

        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        setSize(300, 250);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a, b, c;

            if (e.getSource() == b5) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                return;
            }

            a = Double.parseDouble(t1.getText());
            b = Double.parseDouble(t2.getText());

            if (e.getSource() == b1) {
                c = a + b;
                t3.setText("" + c);
            }
            else if (e.getSource() == b2) {
                c = a - b;
                t3.setText("" + c);
            }
            else if (e.getSource() == b3) {
                c = a * b;
                t3.setText("" + c);
            }
            else if (e.getSource() == b4) {
                if (b == 0) {
                    t3.setText("Cannot divide by zero");
                }
                else {
                    c = a / b;
                    t3.setText("" + c);
                }
            }
        }
        catch (NumberFormatException ex) {
            t3.setText("Enter valid numbers");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
