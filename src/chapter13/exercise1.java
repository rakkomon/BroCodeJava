package chapter13;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // username cannot contain spaces
        // password cannot equal username, the process will fail
        String userName;
        String password;

        System.out.print("Please enter your username: ");
        userName = scanner.nextLine();

        if (userName.isEmpty()){
            System.out.println("Username cannot be empty.");
        } else if (userName.contains(" ")) {
            System.out.println("Username cannot contain spaces.");
        } else {
            System.out.println("Hello " + userName + ".");
        }

        System.out.print("Please enter your password: ");
        password = scanner.nextLine();

        if (password.equalsIgnoreCase(userName)){
            System.out.println("Password cannot be the same as username");
        } else {
            System.out.println("Welcome to the team " + userName + ".");
        }

        scanner.close();
    }
}
