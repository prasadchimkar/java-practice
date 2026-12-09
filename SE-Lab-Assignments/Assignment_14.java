/*Problem Statement:-

Build a simple quiz interface where users can answer multiple-choice questions
using checkbox groups. Manage the layout using BoxLayout. On submission,
calculate the score and display it using a Dialog Box.  */

import java.awt.*;
import java.awt.event.*;

public class QuizApp extends Frame implements ActionListener {

    CheckboxGroup q1Group, q2Group, q3Group;
    Checkbox q1a, q1b, q1c, q1d;
    Checkbox q2a, q2b, q2c, q2d;
    Checkbox q3a, q3b, q3c, q3d;
    Button submit;

    public QuizApp() {
        setTitle("Online Quiz Application");
        setSize(500, 500);
        setLayout(new BorderLayout());

        Panel p1 = new Panel(new GridLayout(5, 1));
        p1.add(new Label("1. Which language is platform independent?"));

        q1Group = new CheckboxGroup();
        q1a = new Checkbox("C", q1Group, false);
        q1b = new Checkbox("Java", q1Group, false);
        q1c = new Checkbox("C++", q1Group, false);
        q1d = new Checkbox("Python", q1Group, false);

        p1.add(q1a);
        p1.add(q1b);
        p1.add(q1c);
        p1.add(q1d);

        Panel p2 = new Panel(new GridLayout(5, 1));
        p2.add(new Label("2. Which method starts an Applet?"));

        q2Group = new CheckboxGroup();
        q2a = new Checkbox("start()", q2Group, false);
        q2b = new Checkbox("main()", q2Group, false);
        q2c = new Checkbox("run()", q2Group, false);
        q2d = new Checkbox("stop()", q2Group, false);

        p2.add(q2a);
        p2.add(q2b);
        p2.add(q2c);
        p2.add(q2d);

        Panel p3 = new Panel(new GridLayout(5, 1));
        p3.add(new Label("3. Which package contains the Frame class?"));

        q3Group = new CheckboxGroup();
        q3a = new Checkbox("java.io", q3Group, false);
        q3b = new Checkbox("java.util", q3Group, false);
        q3c = new Checkbox("java.awt", q3Group, false);
        q3d = new Checkbox("java.net", q3Group, false);

        p3.add(q3a);
        p3.add(q3b);
        p3.add(q3c);
        p3.add(q3d);

        Panel questions = new Panel(new GridLayout(3, 1));
        questions.add(p1);
        questions.add(p2);
        questions.add(p3);

        add(questions, BorderLayout.CENTER);

        submit = new Button("Submit");
        submit.addActionListener(this);
        add(submit, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int score = 0;

        if (q1b.getState()) score++;
        if (q2a.getState()) score++;
        if (q3c.getState()) score++;

        Dialog d = new Dialog(this, "Quiz Result", true);
        d.setLayout(new FlowLayout());

        d.add(new Label("Your Score: " + score + " / 3"));

        Button ok = new Button("OK");

        ok.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                d.dispose();
            }
        });

        d.add(ok);
        d.setSize(220, 120);
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}
