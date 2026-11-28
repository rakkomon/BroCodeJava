package chapter15;

import java.util.Scanner;

public class chapter15 {
    public static void main(String[] args){

        // WEIGHT CONVERSION PROGRAM

        // Declare variables

        // welcome message

        // prompt for user choice

        // option 1 convert lbs to kgs

        // option 2 convert kgs to lbs

        // else print not a valid choice

        Scanner scanner = new Scanner(System.in);

        double kg;
        double lbs;
        int choice;
        double result;

        System.out.println("Welcome to the weight converter program.\n");

        System.out.println("1. lbs to kgs.");
        System.out.println("2. kgs to lbs");
        System.out.println("3. exit\n");

        System.out.print("Type in a number: ");
        choice = scanner.nextInt();

        if (choice == 1){
            System.out.println("Please enter your weight in lbs: ");
            lbs = scanner.nextDouble();
            result = lbs / 2.20462262;

            System.out.printf("Your weight in kgs are: %.2fkgs", result);
        } else if (choice == 2) {
            System.out.print("Please enter your weight in kgs: ");
            kg = scanner.nextDouble();
            result = kg * 2.20462;

            System.out.printf("Your weight in lbs are: %.2flbs", result);
        } else {
            System.out.print("Bye bye!");
        }

        scanner.close();
    }
}
