package chapter19;

import java.util.Scanner;

public class chapter19 {
    public static void main(String[] args){

        // calculator program
        // declare variables
        Scanner scanner = new Scanner(System.in);

        double num1;
        double num2;
        char op;
        double result = 0;
        boolean valid = true;

        // enter first number
        System.out.print("First number: ");
        num1 = scanner.nextDouble();

        System.out.print("Second number: ");
        num2 = scanner.nextDouble();

        System.out.print("Operation ( + - * / ): ");
        op = scanner.next().charAt(0);

        switch (op){
            case '+' -> result = num1 + num2;
            case '-' ->  result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if (num2 == 0){
                    System.out.print("Cannot be divided by 0!");
                    valid = false;
                } else {
                    result = num1 / num2;
                }
            }
            default -> {
                System.out.println("Not a valid operator!");
                valid = false;
            }
        }
        if(valid){
            System.out.println(result);
        }
        scanner.close();
    }


}
