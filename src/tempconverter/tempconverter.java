package tempconverter;

import java.util.Scanner;

public class tempconverter {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // declare variables

        double temp;
        String conv;

        // input

        System.out.print("Enter the temperature: ");
        temp = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit? (C or F): ");
        conv = scanner.next().toUpperCase();

        double result = (conv.equalsIgnoreCase("C")) ? (temp - 32) * 5/9 : (temp * 9/5) + 32;

        System.out.printf("The new temperature is: %.2f°%s", result, conv);


    }
}
