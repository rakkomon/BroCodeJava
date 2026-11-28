package chapter6;

import java.util.Scanner;

public class chapter6 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '¥';
        double total;

        System.out.print("Enter your item: ");
        item = scanner.nextLine();
        System.out.print("Enter the quantity: ");
        quantity = scanner.nextInt();
        System.out.print("Enter the price: ");
        price = scanner.nextDouble();

        total = quantity * price;

        System.out.println("\nYour item will be: " + item);
        System.out.println("The price will be " + currency + price + " each. You would like to have " + quantity + " unit/s.");
        System.out.println("The total will be: " + currency + total);

        scanner.close();
    }
}
