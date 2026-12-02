package dayguessinggame;

import java.util.Scanner;
import java.util.Random;

public class dayguessinggame {
    public static void main(String[] args){

        // day guessing game (monday - sunday)

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String day = "Monday";
        String guess;
        boolean dayValid;
        int attempt = 0;
        int randomNumber = random.nextInt(1,8);

        switch (randomNumber){
            case 1 -> {
                day = "monday";
                dayValid = true;
            }
            case 2 -> {
                day = "tuesday";
                dayValid = true;
            }
            case 3 -> {
                day = "wednesday";
                dayValid = true;
            }
            case 4 -> {
                day = "thursday";
                dayValid = true;
            }
            case 5 -> {
                day = "friday";
                dayValid = true;
            }
            case 6 -> {
                day = "saturday";
                dayValid = true;
            }
            case 7 -> {
                day = "sunday";
                dayValid = true;
            }
            default -> {
                System.out.print("Not a valid input!");
                dayValid = false;
            }
        }

        do {
            System.out.print("Enter a day (Monday > Sunday): ");
            guess = scanner.nextLine().toLowerCase();
            attempt ++;
        } while (!guess.equalsIgnoreCase(day));
        System.out.println("You got it right!");
        System.out.printf("The day is: %s\n", day);
        System.out.printf("Number of attempts: %d", attempt);
    }
}
