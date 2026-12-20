package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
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
            System.out.println("Selected Choice: " + choice);

            switch (choice) {
                case "0" -> running = false;
            }
        }
    }
}
