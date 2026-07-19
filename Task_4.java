// Task-4 CurrencyConverter

import java.util.Scanner;
public class Task_4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("      CURRENCY CONVERTER");
        System.out.println("==================================");

        System.out.println("1. USD");
        System.out.println("2. INR");
        System.out.println("3. EUR");
        System.out.println("4. GBP");

        System.out.print("\nSelect Base Currency (1-4): ");
        int from = sc.nextInt();

        System.out.print("Select Target Currency (1-4): ");
        int to = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        // Convert selected currency to USD
        double usd = 0;

        switch (from) {
            case 1:
                usd = amount;
                break;
            case 2:
                usd = amount / 86.0;
                break;
            case 3:
                usd = amount / 0.85;
                break;
            case 4:
                usd = amount / 0.74;
                break;
            default:
                System.out.println("Invalid Base Currency!");
                sc.close();
                return;
        }

        // Convert USD to target currency
        double result = 0;

        switch (to) {
            case 1:
                result = usd;
                break;
            case 2:
                result = usd * 86.0;
                break;
            case 3:
                result = usd * 0.85;
                break;
            case 4:
                result = usd * 0.74;
                break;
            default:
                System.out.println("Invalid Target Currency!");
                sc.close();
                return;
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Converted Amount = " + result);
        System.out.println("============================");

        sc.close();
    }
}