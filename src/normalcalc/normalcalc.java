package normalcalc;

import java.util.Scanner;

public class normalcalc {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // declare variables

        double fnum;
        double snum;
        String operator;
        double total = 0;

        System.out.print("Enter the first number: ");
        fnum = scanner.nextDouble();

        System.out.print("Enter an operator: ");
        operator = scanner.next();

        System.out.print("Enter the second number: ");
        snum = scanner.nextDouble();

        switch (operator){
            case "+" -> total = fnum + snum;
            case "-" -> total = fnum - snum;
            case "*" -> total = fnum * snum;
            case "/" -> total = fnum / snum;
            default -> System.out.print("It is not a valid operator.");
        }

        System.out.printf("The total is %.2f", total);

    }
}
