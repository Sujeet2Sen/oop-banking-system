package sbi_Bank;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Account> accounts = new ArrayList<>();
    static int accountCounter = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean condition = true;

        while (condition) {

            System.out.println("\nBanking Menu:");
            System.out.println("1) Add Customer");
            System.out.println("2) Change Customer Name");
            System.out.println("3) Check Account Balance");
            System.out.println("4) Deposit Amount");
            System.out.println("5) Withdraw Amount");
            System.out.println("6) Summary of All Accounts");
            System.out.println("7) Quit");

            System.out.print("Enter your option: ");
            int option = sc.nextInt();

            switch (option) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Opening Balance: ");
                    double balance = sc.nextDouble();

                    Account newAccount = new Account(accountCounter, name, balance);
                    accounts.add(newAccount);

                    System.out.println("Account created successfully!");
                    newAccount.displayAccount();

                    accountCounter++;
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    Account acc1 = findAccount(accNo);
                    if (acc1 != null) {
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();
                        acc1.setAccountHolderName(newName);
                        System.out.println("Name updated successfully!");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    Account acc2 = findAccount(accNo);
                    if (acc2 != null) {
                        System.out.println("Balance: " + acc2.getBalance() + " Rs");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    Account acc3 = findAccount(accNo);
                    if (acc3 != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double amount = sc.nextDouble();
                        acc3.deposit(amount);
                        System.out.println("Amount deposited successfully!");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    Account acc4 = findAccount(accNo);
                    if (acc4 != null) {
                        System.out.print("Enter Withdraw Amount: ");
                        double amount = sc.nextDouble();
                        acc4.withdraw(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    for (Account acc : accounts) {
                        acc.displayAccount();
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using Banking System.");
                    condition = false;
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        sc.close();
    }

    // Helper method to find account
    public static Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }
}
