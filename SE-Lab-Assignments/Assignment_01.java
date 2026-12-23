
/*Design and implement a Java program that manages student academic records using OOP principles.

The application should:

1. Store each student's name (String), roll number (int), and marks in multiple subjects (array of integers).
2. Apply String manipulation methods to format the student name appropriately.
3. Calculate and display the total and average marks of the student.*/


import java.util.Scanner;

class Student {
    int rollno;
    String name;
    int[] marks;
    Scanner sc = new Scanner(System.in);

    Student(int rollno, String name, int[] marks) {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

    void input() {
        System.out.println("Enter Rollno:");
        rollno = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter name:");
        name = sc.nextLine();

        System.out.println("Enter marks:");
        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
        }
    }

    void formatname() {
        name = name.trim();
        name = name.toUpperCase();
    }

    int calculatetotal() {
        int total = 0;

        for (int i = 0; i < 5; i++) {
            total = total + marks[i];
        }

        return total;
    }

    double calculateaverage() {
        return calculatetotal() / 5.0;
    }

    void display() {
        System.out.println("-----Student Academic Report-----");
        System.out.println("Rollno = " + rollno);
        System.out.println("Name = " + name);

        System.out.println("Marks:");
        for (int i = 0; i < 5; i++) {
            System.out.println(marks[i] + " ");
        }

        System.out.println("Total = " + calculatetotal());
        System.out.println("Average = " + calculateaverage());
    }
}

public class Main {
    public static void main(String[] args) {
        Student obj = new Student(0, " ", new int[5]);

        obj.input();
        obj.formatname();
        obj.display();
    }
}