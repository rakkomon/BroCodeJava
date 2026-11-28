package chapter4;

import java.util.Scanner;

public class chapter4madlibs {
    public static void main(String[] args){

        // mad libs game

        Scanner scanner = new Scanner(System.in);

        String adj1;
        String adj2;
        String adj3;
        String noun1;
        String v1;

        System.out.print("Enter an adjective (description): ");
        adj1 = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adj2 = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adj3 = scanner.nextLine();
        System.out.print("Enter a verb with -ing (action): ");
        v1 = scanner.nextLine();
        System.out.print("Enter a noun (animal or person): ");
        noun1 = scanner.nextLine();

        System.out.println("Today I went to a " + adj1 + " zoo.");
        System.out.println("In an exhibit, I saw a " + noun1 + ".");
        System.out.println(noun1 + " was" + adj2 + " and " + v1 + "!");
        System.out.println("I was " + adj3 + "!");

        scanner.close();
    }
}
