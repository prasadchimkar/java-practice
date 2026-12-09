/*Problem Statement:-
To design and implement a banking system where multiple threads perform ATM
withdrawals and deposits on shared bank accounts. The system should use 
synchronization techniques to prevent race conditions and handle exceptions
properly. */

import java.util.Scanner;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter roll number: ");
            int rollNo = sc.nextInt();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            FileOutputStream fos = new FileOutputStream("student.txt");

            String data = "Student Name: " + name +
                          "\nRoll Number: " + rollNo +
                          "\nMarks: " + marks;

            fos.write(data.getBytes());
            fos.close();

            FileInputStream fis = new FileInputStream("student.txt");

            System.out.println("\nStudent Details:");

            int ch;
            while ((ch = fis.read()) != -1) {
                System.out.print((char) ch);
            }

            fis.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
