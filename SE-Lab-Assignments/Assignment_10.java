/*Problem Statement:-

Write a Java program to collect student details such as 
Name, Roll Number, and Marks for 4 students. Store the 
details in a text file using "FileOutputStream" and 
read the stored records using "FileInputStream".
.Display the student details in a formatted manner. */

class BankAccount {
    private int balance = 10000;

    synchronized void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        balance = balance + amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited: " + amount);
    }

    synchronized void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (amount > balance) {
            System.out.println(Thread.currentThread().getName()
                    + " - Insufficient balance.");
            return;
        }

        balance = balance - amount;
        System.out.println(Thread.currentThread().getName()
                + " withdrew: " + amount);
    }

    int getBalance() {
        return balance;
    }
}

class ATM extends Thread {
    BankAccount account;

    ATM(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {
        account.deposit(2000);
        account.withdraw(1500);
    }
}

public class BankDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        ATM atm1 = new ATM(account, "ATM 1");
        ATM atm2 = new ATM(account, "ATM 2");
        ATM atm3 = new ATM(account, "ATM 3");

        atm1.start();
        atm2.start();
        atm3.start();

        try {
            atm1.join();
            atm2.join();
            atm3.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }

        System.out.println("Final Balance: " + account.getBalance());
    }
}
