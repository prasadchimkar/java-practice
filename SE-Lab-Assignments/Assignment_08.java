/*Problem Statement:-
To create a Java program that copies data from one file to another 
using a separate thread. Handle exceptions such as FileNotFoundException
and IOException using exception-handling mechanisms. Store error logs in 
a separate error log file. */

import java.io.*;

class FileCopyThread extends Thread {

    public void run() {

        FileInputStream fis = null;
        FileOutputStream fos = null;

        try {
            fis = new FileInputStream("source.txt");
            fos = new FileOutputStream("destination.txt");

            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            System.out.println("File copied successfully.");

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
            logError(e);

        } catch (IOException e) {
            System.out.println("Error while copying file.");
            logError(e);

        } finally {
            try {
                if (fis != null)
                    fis.close();

                if (fos != null)
                    fos.close();

            } catch (IOException e) {
                logError(e);
            }
        }
    }

    public void logError(Exception e) {
        try {
            FileWriter fw = new FileWriter("error.log", true);
            fw.write(e.toString() + "\n");
            fw.close();

        } catch (IOException ex) {
            System.out.println("Unable to write error log.");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        FileCopyThread t = new FileCopyThread();

        // Start the thread
        t.start();
    }
}
