/*Problem Statement:-

Create a simple applet form to accept user details like
name, age, and feedback. Store the entered information 
in a file and handle invalid inputs and file errors using
  exception handling. */

import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class FeedbackForm extends Applet implements ActionListener {

    Label l1, l2, l3, msg;
    TextField name, age;
    TextArea feedback;
    Button save;

    public void init() {
        setLayout(new GridLayout(5, 2, 10, 10));

        l1 = new Label("Enter Name:");
        name = new TextField(20);

        l2 = new Label("Enter Age:");
        age = new TextField(20);

        l3 = new Label("Enter Feedback:");
        feedback = new TextArea(3, 20);

        save = new Button("Save");
        msg = new Label("");

        add(l1);
        add(name);
        add(l2);
        add(age);
        add(l3);
        add(feedback);
        add(save);
        add(msg);

        save.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        String n = name.getText().trim();
        String a = age.getText().trim();
        String f = feedback.getText().trim();

        if (n.isEmpty() || a.isEmpty() || f.isEmpty()) {
            msg.setText("All fields are required!");
            return;
        }

        try {
            int ageValue = Integer.parseInt(a);

            if (ageValue <= 0 || ageValue > 120) {
                msg.setText("Enter valid age (1-120).");
                return;
            }

            FileWriter fw = new FileWriter("feedback.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Name: " + n);
            bw.newLine();
            bw.write("Age: " + ageValue);
            bw.newLine();
            bw.write("Feedback: " + f);
            bw.newLine();
            bw.write("----------------------");
            bw.newLine();

            bw.close();

            msg.setText("Data saved successfully!");

        } catch (NumberFormatException ex) {
            msg.setText("Age must be a number!");

        } catch (IOException ex) {
            msg.setText("Error saving file!");
        }
    }
}
