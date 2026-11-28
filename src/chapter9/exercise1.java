package chapter9;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args){

        // HYPOTENUSE

        Scanner scanner = new Scanner(System.in);

        double a;
        double b;
        double c;

        System.out.print("Please enter a: ");
        a = scanner.nextDouble();
        System.out.print("Please enter b: ");
        b = scanner.nextDouble();

        a = Math.pow(a, 2);
        b = Math.pow(b, 2);

        c = Math.sqrt(a + b);

        System.out.print("The c value is: " + c);

        scanner.close();

    }
}
