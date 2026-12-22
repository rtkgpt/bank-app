package app;

import service.BankService;
import service.impl.BankServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankServiceImpl();

        System.out.println("Welcome to Bank");

        boolean running = true;
        while (running) {
            System.out.println("""
                    1) Open Account
                    2) Deposit
                    3) Withdraw
                    4) Transfer
                    5) Account Statement
                    6) List Account
                    7) Search Account by Name
                    0) Exit
                """);
            System.out.print("Enter your choice: ");
            Scanner sc = new Scanner(System.in);
            String choice = sc.nextLine().trim();
            //System.out.println("Selected Choice: " + choice);

            switch (choice) {
                case "1" -> openAccount(sc, bankService);
                case "2" -> deposit(sc);
                case "3" -> withdraw(sc);
                case "4" -> transfer(sc);
                case "5" -> statement(sc);
                case "6" -> listAccount(sc, bankService);
                case "7" -> searchAccount(sc);
                case "0" -> running = false;
            }
        }
    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Account type (Savings/Current): ");
        String strAccount = sc.nextLine().trim();
        System.out.println("Initial deposit: ");
        String initialDeposit = sc.nextLine().trim();
        Double initial = Double.valueOf(initialDeposit);

        bankService.openAccount(name, email, strAccount);
    }

    private static void deposit(Scanner sc) {
        
    }

    private static void withdraw(Scanner sc) {
        
    }

    private static void transfer(Scanner sc) {
        
    }

    private static void statement(Scanner sc) {
        
    }

    private static void listAccount(Scanner sc, BankService bankService) {
        bankService.listAccounts().forEach(a -> {
            System.out.println(a.getAccountNumber() + " | " + a.getAccountType() + " | " + a.getBalance());
        });
        
    }

    private static void searchAccount(Scanner sc) {
        
    }
}
