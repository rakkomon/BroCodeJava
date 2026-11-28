package chapter21;

import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int age = 0;

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        while (age < 0){
            System.out.println("Your age cannot be negative.");
            System.out.print("Enter your age: ");
            age = scanner.nextInt();
        }

        System.out.printf("You are %d years old, so you are eligible to join.", age);
    }
}
