package basicjava;

import java.util.Scanner;

abstract class Bank {
    abstract public void account_details();
    abstract public void balance();
    abstract public void withdraw();
    abstract public void deposit();
}

class Axis extends Bank { 
    int accountNum;
    String accountName;
    double balance = 1000.0; // starting balance
    
    Scanner sc = new Scanner(System.in);

    @Override
    public void account_details() {
        System.out.print("Enter your account number: ");
        accountNum = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter your account name: ");
        accountName = sc.nextLine();
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNum);
        System.out.println("Account Name: " + accountName);
        System.out.println("Current Balance: " + balance);
    }

    
    @Override
    public void balance() {
        System.out.println("Current Balance: " + balance);
    }

    @Override
    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. New Balance: " + balance);
        }
    }

    @Override
    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        balance += amount;
        System.out.println("Deposit successful. New Balance: " + balance);
    }
}

public class Abstractionbank1{
    public static void main(String[] args) {
        Axis account = new Axis();

    
        account.account_details();
        account.balance();
        account.deposit();
        account.withdraw();
        account.balance();
    }
}

