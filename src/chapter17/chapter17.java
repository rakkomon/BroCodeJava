package chapter17;

import java.util.Scanner;

public class chapter17 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // declare variables
        // menu
        // user can choose to convert to fahrenheit or celcius or exit
        // c to f = (x * 9/5) + 32 // f to c = (f - 32) * 5/9

        int choice;
        double temp;

        System.out.println("Temperature Converter\n");

        System.out.print("Enter your temperature: ");
        temp = scanner.nextDouble();

        System.out.println("1. Convert to celcius");
        System.out.println("2. Convert to fahrenheit\n");
        System.out.print("Please enter your choice: ");

        choice = scanner.nextInt();

        double convert = (choice == 1) ? (temp - 32) * 5 / 9 : temp * 9/5 + 32;

        System.out.printf("Your temperature is %.2f", convert);


    }
}
