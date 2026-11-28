package chapter20;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args){

        // username must be between 4-12 characters
        // username must not contain spaces or underscores

        Scanner scanner = new Scanner(System.in);

        String name;

        System.out.print("Please enter your username: ");
        name = scanner.nextLine();

        if (name.length() < 4|| name.length() > 12){
            System.out.println("Username cannot be shorter than 4 letters or longer than 12 letters.");
        } else if (name.contains(" ") || name.contains("_")) {
            System.out.println("Username cannot contain spaces or underscore.");
        } else {
            System.out.printf("Welcome to the membership %s!", name);
        }

        scanner.close();
    }
}
