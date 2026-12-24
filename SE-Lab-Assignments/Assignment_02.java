

/* Write a menu-driven Java program to implement a banking application. The application should read the customer name, account number, initial balance, rate of interest, contact number, and address.

The application should provide the following methods:

1. createAccount()
2. deposit()
3. withdraw()
4. computeInterest()
5. displayBalance() */


import java.util.Scanner;

class Banking_application {
    String customer_name;
    long account_no;
    long contact_no;
    double rate_of_interest;
    double balance;
    String address;

    Scanner sc = new Scanner(System.in);

    void create_account() {
        System.out.print("Enter customer name: ");
        customer_name = sc.nextLine();

        System.out.print("Enter account number: ");
        account_no = sc.nextLong();

        System.out.print("Enter initial balance: ");
        balance = sc.nextDouble();

        System.out.print("Enter contact number: ");
        contact_no = sc.nextLong();

        System.out.print("Enter rate of interest: ");
        rate_of_interest = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter address: ");
        address = sc.nextLine();
    }

    void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        balance = balance + amount;

        System.out.println("Amount deposited successfully.");
        System.out.println("Current Balance: " + balance);
    }

    void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance = balance - amount;

            System.out.println("Withdrawal Successful.");
            System.out.println("Current Balance: " + balance);
        }
    }

    void compute_interest() {
        double interest = (balance * rate_of_interest) / 100;

        System.out.println("Interest = " + interest);
    }

    void display() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Customer Name : " + customer_name);
        System.out.println("Account Number: " + account_no);
        System.out.println("Balance : " + balance);
        System.out.println("Interest Rate : " + rate_of_interest);
        System.out.println("Contact No : " + contact_no);
        System.out.println("Address : " + address);
    }
}

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Banking_application obj = new Banking_application();

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Compute Interest");
            System.out.println("5. Display");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    obj.create_account();
                    break;

                case 2:
                    obj.deposit();
                    break;

                case 3:
                    obj.withdraw();
                    break;

                case 4:
                    obj.compute_interest();
                    break;

                case 5:
                    obj.display();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using our Banking Application!"
                    );
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}