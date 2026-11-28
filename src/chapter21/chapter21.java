package chapter21;

import java.util.Scanner;

public class chapter21 {
    public static void main(String[] args){

        // take username input
        // stay in loop if no input

        Scanner scanner = new Scanner(System.in);

        String name;

        System.out.print("Please enter your name: ");
        name = scanner.nextLine();

        while (name.isEmpty()){
            System.out.print("Please enter your name: ");
            name = scanner.nextLine();
        }

        System.out.printf("Hello %s!", name);
    }
}
