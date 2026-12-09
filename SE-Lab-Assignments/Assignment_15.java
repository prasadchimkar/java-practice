/*Problem statement:-

Create a Java AWT application that allows users to enter diary entries in a TextArea 
and save them to a file using FileDialog. Use BorderLayout to organize the controls
with nested panels. Include input validation and confirmation dialogs.  */


import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class TextEditor extends Frame implements ActionListener {

    Label label;
    TextArea textArea;
    Button save, clear;
    Panel panel;

    TextEditor() {
        setTitle("Simple Text Editor");
        setSize(500, 400);
        setLayout(new BorderLayout());

        label = new Label("Enter Your Text:");
        add(label, BorderLayout.NORTH);

        textArea = new TextArea();
        add(textArea, BorderLayout.CENTER);

        panel = new Panel();

        save = new Button("Save");
        clear = new Button("Clear");

        panel.add(save);
        panel.add(clear);

        add(panel, BorderLayout.SOUTH);

        save.addActionListener(this);
        clear.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == save) {

            String text = textArea.getText();

            if (text.trim().isEmpty()) {
                showMessage("Please enter some text!");
                return;
            }

            FileDialog fd = new FileDialog(
                this, "Save File", FileDialog.SAVE
            );

            fd.setVisible(true);

            String fileName = fd.getFile();
            String directory = fd.getDirectory();

            if (fileName == null) {
                return;
            }

            try (FileWriter fw =
                new FileWriter(new File(directory, fileName))) {

                fw.write(text);
                showMessage("File saved successfully!");

            } catch (IOException ex) {
                showMessage("Error saving file!");
            }
        }

        if (e.getSource() == clear) {
            textArea.setText("");
        }
    }

    void showMessage(String message) {

        Dialog d = new Dialog(this, "Message", true);
        d.setLayout(new FlowLayout());

        d.add(new Label(message));

        Button ok = new Button("OK");
        ok.addActionListener(e -> d.dispose());

        d.add(ok);
        d.setSize(300, 100);
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }

    public static void main(String[] args) {
        new TextEditor();
    }
}
