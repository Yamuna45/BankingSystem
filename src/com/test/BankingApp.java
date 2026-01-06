package com.test;

import java.util.Scanner;
 
class BankUser {
    String accNum;
    String pin;
    double balance;
 
    BankUser(String accNum, String pin, double balance) {
        this.accNum = accNum;
        this.pin = pin;
        this.balance = balance;
    }
}
 
public class BankingApp {
    private static Scanner sc = new Scanner(System.in);
    
    // Array with capacity for 10 accounts
    private static BankUser[] accounts = new BankUser[10];
    private static int accountCount = 5; // Start with 5 predefined accounts
    private static BankUser loggedInUser = null;
 
    static {
        // Pre-loading the first 5 accounts
        accounts[0] = new BankUser("1001", "1111", 5000.0);
        accounts[1] = new BankUser("1002", "2222", 3000.0);
        accounts[2] = new BankUser("1003", "3333", 1500.0);
        accounts[3] = new BankUser("1004", "4444", 800.0);
        accounts[4] = new BankUser("1005", "5555", 10000.0);
    }
 
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- GLOBAL BANKING PORTAL ---");
            System.out.println("1. Login");
            System.out.println("2. Create New Account");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
 
            switch (choice) {
                case 1: login(); break;
                case 2: createAccount(); break;
                case 3: System.out.println("System Shutdown."); System.exit(0);
                default: System.out.println("Invalid Option.");
            }
        }
    }
 
    private static void createAccount() {
        if (accountCount >= accounts.length) {
            System.out.println("Error: Bank database is full!");
            return;
        }
 
        System.out.print("Enter a New Account Number: ");
        String newAcc = sc.nextLine();
        
        // Check if account number already exists
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accNum.equals(newAcc)) {
                System.out.println("Error: Account number already exists.");
                return;
            }
        }
 
        System.out.print("Set a 4-Digit PIN: ");
        String newPin = sc.nextLine();
        System.out.print("Enter Initial Deposit: ");
        double initialDep = sc.nextDouble();
 
        // Save to the next empty slot in the array
        accounts[accountCount] = new BankUser(newAcc, newPin, initialDep);
        accountCount++;
        System.out.println("Success! Account " + newAcc + " has been created.");
    }
 
    private static void login() {
        System.out.print("Account Number: ");
        String inputAcc = sc.nextLine();
        System.out.print("PIN: ");
        String inputPin = sc.nextLine();
 
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accNum.equals(inputAcc) && accounts[i].pin.equals(inputPin)) {
                loggedInUser = accounts[i];
                System.out.println("\nWelcome back, " + inputAcc + "!");
                bankingMenu();
                return;
            }
        }
        System.out.println("Invalid Account or PIN.");
    }
 
    private static void bankingMenu() {
        while (loggedInUser != null) {
            System.out.println("\n--- ACCOUNT DASHBOARD (" + loggedInUser.accNum + ") ---");
            System.out.println("1. Balance\n2. Deposit\n3. Withdraw\n4. Transfer\n5. Logout");
            int op = sc.nextInt();
 
            switch (op) {
                case 1: System.out.println("Current Balance: $" + loggedInUser.balance); break;
                case 2:
                    System.out.print("Amount: ");
                    double dAmt = sc.nextDouble();
                    loggedInUser.balance += dAmt;
                    System.out.println("New Balance: $" + loggedInUser.balance);
                    break;
                case 3:
                    System.out.print("Amount: ");
                    double wAmt = sc.nextDouble();
                    if (wAmt <= loggedInUser.balance) {
                        loggedInUser.balance -= wAmt;
                        System.out.println("New Balance: $" + loggedInUser.balance);
                    } else System.out.println("Insufficient funds.");
                    break;
                case 4: performTransfer(); break;
                case 5: loggedInUser = null; break;
            }
        }
    }
 
    private static void performTransfer() {
        System.out.print("Recipient Acc Number: ");
        sc.nextLine();
        String targetAcc = sc.nextLine();
        System.out.print("Amount: ");
        double tAmt = sc.nextDouble();
 
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accNum.equals(targetAcc)) {
                if (tAmt <= loggedInUser.balance) {
                    loggedInUser.balance -= tAmt;
                    accounts[i].balance += tAmt;
                    System.out.println("Transfer Success!");
                } else System.out.println("Insufficient funds.");
                return;
            }
        }
        System.out.println("Recipient not found.");
    }
}
 
 