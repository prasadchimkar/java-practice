/*Problem Statement:-
Develop a Java program that creates two threads. One thread prints even numbers, 
while the other prints odd numbers within a given range. Use appropriate 
synchronization to prevent overlapping outputs and include exception 
handling for invalid input ranges.*/

import java.util.Scanner;

class Number {
    int start;
    int end;

    Number(int start, int end) {
        this.start = start;
        this.end = end;
    }

    synchronized void printeven() {
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                System.out.println("even:" + i);
            }
        }
    }

    synchronized void printodd() {
        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                System.out.println("odd:" + i);
            }
        }
    }
}

class Eventhread extends Thread {
    Number obj;

    Eventhread(Number obj) {
        this.obj = obj;
    }

    public void run() {
        obj.printeven();
    }
}

class Oddthread extends Thread {
    Number obj;

    Oddthread(Number obj) {
        this.obj = obj;
    }

    public void run() {
        obj.printodd();
    }
}

class Sample_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter starting number:");
            int start = sc.nextInt();

            System.out.println("Enter ending number:");
            int end = sc.nextInt();

            if (start > end) {
                throw new IllegalArgumentException("Invalid range!");
            }

            Number obj = new Number(start, end);

            Eventhread even = new Eventhread(obj);
            Oddthread odd = new Oddthread(obj);

            even.start();
            odd.start();

            even.join();
            odd.join();

            System.out.println("Both threads completed:");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted:");

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter valid integer values:");

        } finally {
            sc.close();
        }
    }
}
