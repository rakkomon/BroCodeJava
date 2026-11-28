package shoppingcart;

import java.util.Scanner;

public class shoppingcart {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        double total;
        char currency = '¥';

        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();

        System.out.print("Quantity: ");
        quantity = scanner.nextInt();

        System.out.print("Price per unit: ");
        price = scanner.nextDouble();

        total = quantity * price;

        System.out.printf("The item is: %s\n", item);
        System.out.printf("The quantity is: %d\n", quantity);
        System.out.printf("The total will be: ¥%.2f\n", total);
    }
}
